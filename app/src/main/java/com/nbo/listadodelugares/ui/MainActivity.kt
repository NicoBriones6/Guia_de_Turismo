package com.nbo.listadodelugares.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.nbo.listadodelugares.adapter.TurismAdapter
import com.nbo.listadodelugares.databinding.ActivityMainBinding
import com.nbo.listadodelugares.model.Turism
import com.nbo.listadodelugares.viewmodel.MainViewModel
import kotlinx.coroutines.flow.collectLatest

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    private lateinit var adapter: TurismAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        lifecycleScope.launchWhenCreated {
            viewModel.getTurismList().collect {
                initRecyclerView(it)
            }
        }

    }

    private fun initRecyclerView(list: List<Turism>){
        adapter = TurismAdapter(list)
        binding.recyclerViewTurisms.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL,false)
        binding.recyclerViewTurisms.adapter = adapter
        onItemSelected()
    }

    private fun onItemSelected(){
        adapter.onClick = {
            id ->
            lifecycleScope.launchWhenCreated {
                viewModel.getTurismById(id).collectLatest {
                    turism -> turism?.let {
                        startActivity(Intent(applicationContext, TurismDetailActivity::class.java).apply {
                            putExtra("BUNDLE", Bundle().apply {
                                putParcelable("TURISM",turism)
                            })
                        })
                    }
                }
            }
        }

    }

}