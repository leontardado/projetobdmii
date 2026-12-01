package com.example.projetopdmii;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/*
* A ideia desse metodo e MAPEAR os elementos do nosso "layout.xml"
*/
public class SlideHolder extends RecyclerView.ViewHolder {

    public TextView titulo, tipo, texto;
    public ImageView imagem;
    public Button btnVoltar, btnQuiz;

    //construtor dessa classe
    public SlideHolder(@NonNull View itemView) {
        super(itemView);

        titulo = itemView.findViewById(R.id.titulo);
        texto = itemView.findViewById(R.id.texto);
        imagem = itemView.findViewById(R.id.imageView3);
        tipo = itemView.findViewById(R.id.tipo);
        btnVoltar = itemView.findViewById(R.id.btnVoltar);
        btnQuiz = itemView.findViewById(R.id.btnQuiz);
    }
}
