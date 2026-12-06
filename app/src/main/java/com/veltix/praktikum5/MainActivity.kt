package com.veltix.praktikum5

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ListView
import android.widget.TextView

class MainActivity : LoggedActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var adapter: MahasiswaAdapter
    private lateinit var btnSort: Button
    private lateinit var tvJudulDaftar: TextView
    private val studentList = mutableListOf<Mahasiswa>()

    private var sortByNim = false
    private var jumlahKlikUrut = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = DatabaseHelper(this)
        adapter = MahasiswaAdapter(this, studentList)
        btnSort = findViewById(R.id.btnSort)
        tvJudulDaftar = findViewById(R.id.tvJudulDaftar)
        val listView = findViewById<ListView>(R.id.listMahasiswa)
        listView.adapter = adapter

        findViewById<Button>(R.id.btnAdd).setOnClickListener {
            startActivity(Intent(this, FormActivity::class.java))
        }

        btnSort.setOnClickListener {
            sortByNim = !sortByNim
            jumlahKlikUrut++
            loadData()
        }

        listView.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra(DetailActivity.EXTRA_ID, studentList[position].id)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        loadData()
    }

    private fun loadData() {
        studentList.clear()
        studentList.addAll(db.getAllMahasiswa(sortByNim))
        adapter.notifyDataSetChanged()
        btnSort.text = if (sortByNim) "Urut: NIM" else "Urut: Nama"
        tvJudulDaftar.text = "Data Mahasiswa (Urut: $jumlahKlikUrut x)"
        Log.i("Data", "Memuat ${studentList.size} baris, sortByNim=$sortByNim, klikUrut=$jumlahKlikUrut")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean(KEY_SORT_BY_NIM, sortByNim)
        outState.putInt(KEY_JUMLAH_KLIK_URUT, jumlahKlikUrut)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        sortByNim = savedInstanceState.getBoolean(KEY_SORT_BY_NIM, false)
        jumlahKlikUrut = savedInstanceState.getInt(KEY_JUMLAH_KLIK_URUT, 0)
    }

    companion object {
        private const val KEY_SORT_BY_NIM = "sort_by_nim"
        private const val KEY_JUMLAH_KLIK_URUT = "jumlah_klik_urut"
    }
}