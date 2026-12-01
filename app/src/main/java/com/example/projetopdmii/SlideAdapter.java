package com.example.projetopdmii;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

/*
* CLASSE ADAPTER
* Tem como funcao juntar tudo: Activity3, layout.xml e SlideHolder
*/
public class SlideAdapter extends RecyclerView.Adapter<SlideHolder> {

    private ArrayList<Slide> lista; //objeto lista do tipo da classe Slide (nome, imagem e texto, lembra?)

    public SlideAdapter(ArrayList<Slide> lista){
        this.lista = lista;
    }

    @NonNull
    @Override
    public SlideHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout, parent, false);
        return new SlideHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SlideHolder holder, int position) {
        holder.titulo.setText(lista.get(position).getTitulo());
        holder.texto.setText(lista.get(position).getTexto());
        holder.imagem.setImageResource(lista.get(position).getImagem());
        holder.tipo.setText(lista.get(position).getTipo());

        if (holder.btnVoltar != null) {
            holder.btnVoltar.setOnClickListener(v -> {
                Context context = v.getContext();
                if (context instanceof Activity3) {
                    ((Activity3) context).voltarParaInicio();
                } else {
                    Intent intent = new Intent(context, MainActivity.class);
                    context.startActivity(intent);
                }
            });
        }

        if (holder.btnQuiz != null) {
            holder.btnQuiz.setOnClickListener(v -> {
                Context context = v.getContext();
                Intent intent = new Intent(context, QuizActivity.class);
                context.startActivity(intent);
            });
        }
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }
}
