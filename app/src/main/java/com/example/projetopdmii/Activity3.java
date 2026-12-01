package com.example.projetopdmii;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;

public class Activity3 extends AppCompatActivity implements View.OnClickListener, MediaPlayer.OnCompletionListener {

    private ArrayList<Playlist> listaMusica;
    private ViewPager2 viewPager;
    private ArrayList<Slide> lista;
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //musica de fundo
        listaMusica = new ArrayList<Playlist>();
        listaMusica.add(new Playlist("Música teste2", R.raw.forrodofarol_quincasmoreira));
        //

        mediaPlayer = MediaPlayer.create(this, listaMusica.get(0).getMusica());
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }

        viewPager = findViewById(R.id.viewPager);

        //instanciar a lista, para que ela exista na memoria
        lista = new ArrayList<Slide>();
        lista.add(new Slide("Slide 1", R.drawable.everlong, "Everlong” fala sobre conexão, desejo e a vontade de permanecer próximo de alguém. A música transmite a sensação de encontrar uma pessoa capaz de fazer o mundo parecer diferente, como se aquele momento pudesse durar para sempre. ", "Música 1"));
        lista.add(new Slide("Slide 2", R.drawable.karmapolice, "Everlong” fala sobre conexão, desejo e a vontade de permanecer próximo de alguém. A música transmite a sensação de encontrar uma pessoa capaz de fazer o mundo parecer diferente, como se aquele momento pudesse durar para sempre. ", "Música 2"));
        lista.add(new Slide("Slide 3", R.drawable.in_the_aeroplane_over_the_sea_capa_1, "In the Aeroplane Over the Sea”, encontramos uma reflexão mais abstrata sobre a vida, a morte, o amor e a passagem do tempo. A música mistura imagens estranhas e poéticas para expressar a sensação de estar vivo e, ao mesmo tempo, perceber que a vida é passageira. Essa combinação de beleza e melancolia é uma das características mais marcantes da canção.", "Música 3"));
        lista.add(new Slide("Slide 4", R.drawable.beegee_1, "I Started a Joke”, por outro lado, trabalha principalmente com a ironia e a solidão. A letra apresenta alguém que percebe que suas próprias ações contribuíram para o sofrimento e para o afastamento das outras pessoas. Existe uma tristeza particular nessa percepção, porque o personagem parece compreender seus erros apenas depois que as consequências já aconteceram.\n\n", "Música 4"));
        lista.add(new Slide("Slide 5", R.drawable.ab67616d0000b273f6e31941d10e4819d290af41, "When the Sun Hits” transmite uma sensação mais contemplativa. Sua sonoridade cria uma atmosfera quase etérea, enquanto a música parece representar a intensidade de uma experiência emocional que é difícil de colocar em palavras. O contraste entre a delicadeza dos vocais e a força das guitarras faz com que a canção pareça ao mesmo tempo distante e íntima.", "Música 5"));

        //passando para o construtor de SlideAdapter nossa lista
        SlideAdapter adapter = new SlideAdapter(lista);
        viewPager.setAdapter(adapter);
    }

    public void voltarParaInicio() {
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
            mediaPlayer = null;
        }
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }

    @Override
    public void onClick(View view) {
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    //METODO QUE É CHAMADO AUTOMATICAMENTE QUAND A MUSICA ACABA
    @Override
    public void onCompletion(MediaPlayer mediaPlayer) {
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
    }
}