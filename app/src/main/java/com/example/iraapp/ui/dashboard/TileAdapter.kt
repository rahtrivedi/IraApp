package com.example.iraapp.ui.dashboard

import android.media.MediaPlayer
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.iraapp.R
import com.example.iraapp.model.DataItem

class TileAdapter(
    private var items: List<DataItem>
) : RecyclerView.Adapter<TileAdapter.TileViewHolder>() {

    private var mediaPlayer: MediaPlayer? = null

    // ViewHolder
    inner class TileViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.tileImage)
        val textView: TextView = itemView.findViewById(R.id.tileText)

        init {
            itemView.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    val item = items[position]
                    val audioUri = item.audioFileUri
                    if (!audioUri.isNullOrEmpty()) {
                        playAudio(itemView, audioUri)
                    }
                }
            }
        }
    }

    private fun playAudio(view: View, audioUri: String) {
        // Release any previous mediaPlayer
        mediaPlayer?.release()
        mediaPlayer = null

        mediaPlayer = MediaPlayer().apply {
            try {
                setDataSource(view.context, Uri.parse(audioUri))
                prepare()
                start()
                setOnCompletionListener {
                    release()
                    mediaPlayer = null
                }
            } catch (e: Exception) {
                e.printStackTrace()
                // Optionally show a message to user about audio error
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TileViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tile, parent, false)
        return TileViewHolder(view)
    }

    override fun onBindViewHolder(holder: TileViewHolder, position: Int) {
        val item = items[position]

        // Set label
        holder.textView.text = item.name

        // Set image from drawable name
        val resId = holder.itemView.context.resources.getIdentifier(
            item.pictureUri,
            "drawable",
            holder.itemView.context.packageName
        )

        if (resId != 0) {
            holder.imageView.setImageResource(resId)
        } else {
            holder.imageView.setImageResource(R.drawable.ic_placeholder) // optional fallback
        }
    }

    override fun getItemCount(): Int = items.size

    fun updateItems(newItems: List<DataItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    // Call this from fragment/activity onDestroy to clean up
    fun releasePlayer() {
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
