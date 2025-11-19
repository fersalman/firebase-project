package com.example.firebaseExample.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.firebaseExample.R
import com.example.firebaseExample.domain.model.New

class NewsFragment : Fragment() {

    private lateinit var viewModel: NewViewModel
    private lateinit var listView: ListView
    private lateinit var adapter: ArrayAdapter<String>
    private val displayList = mutableListOf<String>()
    private val news = mutableListOf<New>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val v = inflater.inflate(R.layout.fragment_news, container, false)
        listView = v.findViewById(R.id.listViewNews)
        val titleEditText:EditText = v.findViewById(R.id.etTitle)
        val contentEditText:EditText = v.findViewById(R.id.etContent)
        val authorEditText:EditText = v.findViewById(R.id.etAuthor)

        val btnAdd: Button = v.findViewById(R.id.btnAddNews)
        adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, displayList)
        listView.adapter = adapter

        viewModel = ViewModelProvider(requireActivity())[NewViewModel::class.java]

        viewModel.newsList.observe(viewLifecycleOwner) { list ->
            news.clear()
            news.addAll(list)
            displayList.clear()
            displayList.addAll(list.map { "${it.title}\n${it.content?.take(60)}" })
            adapter.notifyDataSetChanged()
        }
        viewModel.error.observe(viewLifecycleOwner) { err ->
            err?.let { Toast.makeText(requireContext(), it, Toast.LENGTH_LONG).show() }
        }

        viewModel.getAllNews()

        btnAdd.setOnClickListener {
            val title = titleEditText.text.toString().trim()
            val content = contentEditText.text.toString().trim()
            val author = authorEditText.text.toString().trim()

            if (title.isNotEmpty() && content.isNotEmpty() && author.isNotEmpty()) {
                viewModel.addNew(title, content, author)
                Toast.makeText(requireContext(), "Saving news...", Toast.LENGTH_SHORT).show()
                viewModel.getAllNews()
            } else {
                Toast.makeText(requireContext(), "One of the fields is empty", Toast.LENGTH_SHORT).show()
            }
        }
        return v
    }
}


