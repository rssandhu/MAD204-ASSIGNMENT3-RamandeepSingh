package com.example.assignment2notesmediamanager

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.assignment2notesmediamanager.R
import com.example.assignment2notesmediamanager.Note
import com.example.assignment2notesmediamanager.databinding.FragmentNotesBinding
import kotlinx.coroutines.launch

class NotesFragment : Fragment() {

    private var _binding: FragmentNotesBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: NoteAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNotesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupFAB()
    }

    private fun setupRecyclerView() {
        adapter = NoteAdapter(
            onEdit = { note -> showAddEditDialog(note) },
            onDelete = { note -> /* TODO: delete logic */ },
            onToggleFavorite = { /* TODO: favorite logic */ }
        )
        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(context)
        // Show empty list initially
        adapter.submitList(emptyList())
    }

    private fun setupFAB() {
        binding.fabAdd.setOnClickListener {
            showAddEditDialog()
        }
    }

    private fun showAddEditDialog(note: Note? = null) {
        val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_note, null)
        val etTitle = dialogView.findViewById<EditText>(R.id.etTitle)
        val etContent = dialogView.findViewById<EditText>(R.id.etContent)

        if (note != null) {
            etTitle.setText(note.title)
            etContent.setText(note.content)
        }

        AlertDialog.Builder(requireContext())
            .setTitle(if (note == null) "Add Note" else "Edit Note")
            .setView(dialogView)
            .setPositiveButton("Save") { _, _ ->
                val title = etTitle.text.toString()
                val content = etContent.text.toString()
                if (title.isNotBlank()) {
                    val newNote = Note(0, title, content)
                    // Simulate save - print to log
                    println("Saved note: $title")
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
