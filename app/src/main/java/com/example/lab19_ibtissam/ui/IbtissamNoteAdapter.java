package com.example.lab19_ibtissam.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab19_ibtissam.R;
import com.example.lab19_ibtissam.data.local.IbtissamNote;

import java.util.ArrayList;
import java.util.List;

public class IbtissamNoteAdapter extends RecyclerView.Adapter<IbtissamNoteAdapter.IbtissamNoteHolder> {

    private List<IbtissamNote> notesIbtissam = new ArrayList<>();
    private OnItemLongClickListenerIbtissam longClickListenerIbtissam;

    public interface OnItemLongClickListenerIbtissam {
        void onItemLongClickIbtissam(IbtissamNote note);
    }

    public void setNotesIbtissam(List<IbtissamNote> notes) {
        this.notesIbtissam = notes;
        notifyDataSetChanged();
    }

    public void setOnItemLongClickListenerIbtissam(OnItemLongClickListenerIbtissam listener) {
        this.longClickListenerIbtissam = listener;
    }

    @NonNull
    @Override
    public IbtissamNoteHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.note_item_ibtissam, parent, false);
        return new IbtissamNoteHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull IbtissamNoteHolder holder, int position) {
        IbtissamNote currentNote = notesIbtissam.get(position);
        holder.tvTitreIbtissam.setText(currentNote.getTitreIbtissam());
        holder.tvDescriptionIbtissam.setText(currentNote.getDescriptionIbtissam());
    }

    @Override
    public int getItemCount() {
        return notesIbtissam.size();
    }

    class IbtissamNoteHolder extends RecyclerView.ViewHolder {
        private final TextView tvTitreIbtissam;
        private final TextView tvDescriptionIbtissam;

        public IbtissamNoteHolder(@NonNull View itemView) {
            super(itemView);
            tvTitreIbtissam = itemView.findViewById(R.id.tvTitreIbtissam);
            tvDescriptionIbtissam = itemView.findViewById(R.id.tvDescriptionIbtissam);

            itemView.setOnLongClickListener(v -> {
                int position = getAdapterPosition();
                if (longClickListenerIbtissam != null && position != RecyclerView.NO_POSITION) {
                    longClickListenerIbtissam.onItemLongClickIbtissam(notesIbtissam.get(position));
                    return true;
                }
                return false;
            });
        }
    }
}
