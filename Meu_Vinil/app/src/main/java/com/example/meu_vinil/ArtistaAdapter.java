package com.example.meu_vinil;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.PopupMenu;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ArtistaAdapter extends RecyclerView.Adapter<ArtistaAdapter.ArtistaViewHolder> {

    private List<Artista> artistas;
    private OnArtistaListener listener;

    public interface OnArtistaListener {
        void onEdit(Artista artista);
        void onDelete(Artista artista);
    }

    public ArtistaAdapter(List<Artista> artistas, OnArtistaListener listener) {
        this.artistas = artistas;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ArtistaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_artista, parent, false);
        return new ArtistaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ArtistaViewHolder holder, int position) {
        Artista artista = artistas.get(position);
        holder.tvNome.setText(artista.nome);

        holder.itemView.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(v.getContext(), v);
            popup.getMenu().add("Editar");
            popup.getMenu().add("Excluir");
            popup.setOnMenuItemClickListener(item -> {
                if (item.getTitle().equals("Editar")) listener.onEdit(artista);
                else listener.onDelete(artista);
                return true;
            });
            popup.show();
        });
    }

    @Override
    public int getItemCount() { return artistas.size(); }

    public void setArtistas(List<Artista> lista) {
        this.artistas = lista;
        notifyDataSetChanged();
    }

    static class ArtistaViewHolder extends RecyclerView.ViewHolder {
        TextView tvNome;
        ArtistaViewHolder(View v) { super(v); tvNome = v.findViewById(R.id.tvNomeArtista); }
    }
}