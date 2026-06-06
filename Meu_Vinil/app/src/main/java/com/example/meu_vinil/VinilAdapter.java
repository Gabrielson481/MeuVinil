package com.example.meu_vinil;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.PopupMenu;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class VinilAdapter extends RecyclerView.Adapter<VinilAdapter.VinilViewHolder> {

    private List<Vinil> vinis;
    private OnVinilListener listener;

    public interface OnVinilListener {
        void onEdit(Vinil vinil);
        void onDelete(Vinil vinil);
    }

    public VinilAdapter(List<Vinil> vinis, OnVinilListener listener) {
        this.vinis = vinis;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VinilViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_vinil, parent, false);
        return new VinilViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VinilViewHolder holder, int position) {
        Vinil v = vinis.get(position);
        holder.tvTitulo.setText(v.titulo);
        holder.tvArtistaAno.setText(v.artista + " (" + v.anoLancamento + ")");

        holder.itemView.setOnClickListener(v_click -> {
            PopupMenu popup = new PopupMenu(v_click.getContext(), v_click);
            popup.getMenu().add("Editar");
            popup.getMenu().add("Excluir");
            popup.setOnMenuItemClickListener(item -> {
                if (item.getTitle().equals("Editar")) listener.onEdit(v);
                else listener.onDelete(v);
                return true;
            });
            popup.show();
        });
    }

    @Override
    public int getItemCount() { return vinis.size(); }

    public void setVinis(List<Vinil> lista) {
        this.vinis = lista;
        notifyDataSetChanged();
    }

    static class VinilViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitulo, tvArtistaAno;
        VinilViewHolder(View v) { super(v);
            tvTitulo = v.findViewById(R.id.tvTituloVinil);
            tvArtistaAno = v.findViewById(R.id.tvArtistaAno);
        }
    }
}