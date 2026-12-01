package com.example.projetopdmii;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.List;

public class QuizActivity extends AppCompatActivity implements View.OnClickListener {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private Toolbar toolbarQuiz;
    private TextView tvAcertos, tvErros, tvPerguntaContador, tvPorcentagem, tvPerguntaTexto;
    private ProgressBar progressBarQuiz;
    private RadioGroup rgOpcoes;
    private RadioButton rbOpcao1, rbOpcao2, rbOpcao3, rbOpcao4;
    private Button btnVerificar, btnProximo;

    private List<Pergunta> listaPerguntas;
    private int indexAtual = 0;
    private int acertos = 0;
    private int erros = 0;
    private boolean verificado = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quiz);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.drawerLayoutQuiz), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        toolbarQuiz = findViewById(R.id.toolbarQuiz);
        drawerLayout = findViewById(R.id.drawerLayoutQuiz);
        navigationView = findViewById(R.id.navigationView);

        DrawerHelper.setupDrawer(this, drawerLayout, navigationView, toolbarQuiz, R.id.nav_quiz);

        tvAcertos = findViewById(R.id.tvAcertos);
        tvErros = findViewById(R.id.tvErros);
        tvPerguntaContador = findViewById(R.id.tvPerguntaContador);
        tvPorcentagem = findViewById(R.id.tvPorcentagem);
        tvPerguntaTexto = findViewById(R.id.tvPerguntaTexto);

        progressBarQuiz = findViewById(R.id.progressBarQuiz);

        rgOpcoes = findViewById(R.id.rgOpcoes);
        rbOpcao1 = findViewById(R.id.rbOpcao1);
        rbOpcao2 = findViewById(R.id.rbOpcao2);
        rbOpcao3 = findViewById(R.id.rbOpcao3);
        rbOpcao4 = findViewById(R.id.rbOpcao4);

        btnVerificar = findViewById(R.id.btnVerificar);
        btnProximo = findViewById(R.id.btnProximo);

        btnVerificar.setOnClickListener(this);
        btnProximo.setOnClickListener(this);

        carregarPerguntas();
        atualizarPerguntaUI();
    }

    private void carregarPerguntas() {
        listaPerguntas = new ArrayList<>();
        listaPerguntas.add(new Pergunta("Qual componente do Android é usado para exibir um texto na tela?", "Button", "TextView", "ImageView", "SeekBar", "B"));
        listaPerguntas.add(new Pergunta("Qual método do ciclo de vida de uma Activity é chamado na sua criação?", "onStart()", "onCreate()", "onResume()", "onPause()", "B"));
        listaPerguntas.add(new Pergunta("Qual classe é utilizada para reproduzir arquivos de áudio no Android?", "MediaPlayer", "AudioView", "SoundManager", "PlayAudio", "A"));
        listaPerguntas.add(new Pergunta("Qual layout organiza seus componentes filhos em uma única direção?", "ConstraintLayout", "LinearLayout", "FrameLayout", "RelativeLayout", "B"));
        listaPerguntas.add(new Pergunta("Qual arquivo do projeto declara componentes como Activities e permissões?", "build.gradle", "strings.xml", "AndroidManifest.xml", "styles.xml", "C"));
        listaPerguntas.add(new Pergunta("Qual componente é usado para capturar entrada de texto do usuário?", "TextView", "EditText", "RadioButton", "CheckBox", "B"));
        listaPerguntas.add(new Pergunta("Como se chama o evento de clique em um botão no Android?", "onPress", "onClick", "onTouch", "onHover", "B"));
        listaPerguntas.add(new Pergunta("Qual classe é utilizada para navegar entre duas Activities?", "Intent", "Router", "Navigator", "Dispatcher", "A"));
        listaPerguntas.add(new Pergunta("Qual pasta no Android contém arquivos de mídia e imagens?", "res/values", "res/layout", "res/drawable", "res/xml", "C"));
        listaPerguntas.add(new Pergunta("Qual componente exibe uma lista deslizável e eficiente de itens no Android?", "ScrollView", "RecyclerView", "CardView", "LinearLayout", "B"));
        listaPerguntas.add(new Pergunta("Qual método da classe Activity é chamado para fechar a tela atual?", "stop()", "destroy()", "finish()", "close()", "C"));
        listaPerguntas.add(new Pergunta("Qual classe permite agendar a execução de tarefas ou atualizações na UI?", "Handler", "Threader", "TimerView", "SyncTask", "A"));
        listaPerguntas.add(new Pergunta("Qual componente exibe uma barra de progresso ajustável pelo usuário?", "ProgressBar", "SeekBar", "RatingBar", "Switch", "B"));
        listaPerguntas.add(new Pergunta("Qual extensão é usada nos arquivos de layout visual do Android?", ".java", ".kt", ".xml", ".json", "C"));
        listaPerguntas.add(new Pergunta("Qual componente serve para paginar telas deslizando horizontalmente?", "ViewPager2", "GridView", "ListView", "ScrollView", "A"));
        listaPerguntas.add(new Pergunta("O que significa APK em desenvolvimento Android?", "Android Package Kit", "Android Program Key", "Application Process Kernel", "Android Private Key", "A"));
        listaPerguntas.add(new Pergunta("Qual elemento visual atribui bordas arredondadas e elevação a um container?", "CardView", "FrameLayout", "ImageView", "TextView", "A"));
        listaPerguntas.add(new Pergunta("Qual método inicia a execução da música na classe MediaPlayer?", "play()", "start()", "run()", "begin()", "B"));
        listaPerguntas.add(new Pergunta("Em qual arquivo definimos as dependências do projeto Android?", "AndroidManifest.xml", "build.gradle.kts", "strings.xml", "colors.xml", "B"));
        listaPerguntas.add(new Pergunta("Qual componente exibe uma barra superior com título e ações na tela?", "Toolbar", "StatusBar", "NavigationBar", "BottomView", "A"));
    }

    private void atualizarPerguntaUI() {
        if (indexAtual >= listaPerguntas.size()) {
            Toast.makeText(this, "Parabéns! Você concluiu o Quiz! Acertos: " + acertos + " | Erros: " + erros, Toast.LENGTH_LONG).show();
            return;
        }

        verificado = false;
        Pergunta p = listaPerguntas.get(indexAtual);

        tvPerguntaTexto.setText(p.getPergunta());
        rbOpcao1.setText(p.getOpcaoA());
        rbOpcao2.setText(p.getOpcaoB());
        rbOpcao3.setText(p.getOpcaoC());
        rbOpcao4.setText(p.getOpcaoD());

        rgOpcoes.clearCheck();
        resetarEstilosOpcoes();

        int numeroPergunta = indexAtual + 1;
        int totalPerguntas = listaPerguntas.size();
        tvPerguntaContador.setText(String.format(getString(R.string.pergunta_contador_format), numeroPergunta, totalPerguntas));

        int progresso = (numeroPergunta * 100) / totalPerguntas;
        progressBarQuiz.setProgress(progresso);
        tvPorcentagem.setText(String.format(getString(R.string.porcentagem_format), progresso));

        tvAcertos.setText(String.format(getString(R.string.acertos_format), acertos));
        tvErros.setText(String.format(getString(R.string.erros_format), erros));
    }

    private void resetarEstilosOpcoes() {
        rbOpcao1.setBackgroundResource(R.drawable.bg_option_item);
        rbOpcao2.setBackgroundResource(R.drawable.bg_option_item);
        rbOpcao3.setBackgroundResource(R.drawable.bg_option_item);
        rbOpcao4.setBackgroundResource(R.drawable.bg_option_item);
    }

    private RadioButton getRadioButtonPorLetra(String letra) {
        if ("A".equalsIgnoreCase(letra)) return rbOpcao1;
        if ("B".equalsIgnoreCase(letra)) return rbOpcao2;
        if ("C".equalsIgnoreCase(letra)) return rbOpcao3;
        if ("D".equalsIgnoreCase(letra)) return rbOpcao4;
        return null;
    }

    private String getLetraSelecionada() {
        int selectedId = rgOpcoes.getCheckedRadioButtonId();
        if (selectedId == R.id.rbOpcao1) return "A";
        if (selectedId == R.id.rbOpcao2) return "B";
        if (selectedId == R.id.rbOpcao3) return "C";
        if (selectedId == R.id.rbOpcao4) return "D";
        return null;
    }

    private void verificarResposta() {
        if (verificado) {
            Toast.makeText(this, "Esta pergunta já foi verificada. Clique em Próximo.", Toast.LENGTH_SHORT).show();
            return;
        }

        String selecaoLetra = getLetraSelecionada();
        if (selecaoLetra == null) {
            Toast.makeText(this, "Por favor, selecione uma opção!", Toast.LENGTH_SHORT).show();
            return;
        }

        verificado = true;
        Pergunta p = listaPerguntas.get(indexAtual);
        RadioButton rbSelecionado = getRadioButtonPorLetra(selecaoLetra);
        RadioButton rbCorreto = getRadioButtonPorLetra(p.getGabarito());

        boolean acertou = selecaoLetra.equalsIgnoreCase(p.getGabarito());
        if (!acertou) {
            // Se o gabarito foi salvo como texto exato e não letra, testa a correspondência por texto
            if ("A".equalsIgnoreCase(selecaoLetra) && p.getOpcaoA().equalsIgnoreCase(p.getGabarito())) acertou = true;
            if ("B".equalsIgnoreCase(selecaoLetra) && p.getOpcaoB().equalsIgnoreCase(p.getGabarito())) acertou = true;
            if ("C".equalsIgnoreCase(selecaoLetra) && p.getOpcaoC().equalsIgnoreCase(p.getGabarito())) acertou = true;
            if ("D".equalsIgnoreCase(selecaoLetra) && p.getOpcaoD().equalsIgnoreCase(p.getGabarito())) acertou = true;
        }

        if (acertou) {
            acertos++;
            if (rbSelecionado != null) {
                rbSelecionado.setBackgroundResource(R.drawable.bg_option_correct);
            }
            Toast.makeText(this, "Resposta Correta!", Toast.LENGTH_SHORT).show();
        } else {
            erros++;
            if (rbSelecionado != null) {
                rbSelecionado.setBackgroundResource(R.drawable.bg_option_wrong);
            }
            if (rbCorreto != null) {
                rbCorreto.setBackgroundResource(R.drawable.bg_option_correct);
            }
            Toast.makeText(this, "Resposta Incorreta!", Toast.LENGTH_SHORT).show();
        }

        tvAcertos.setText(String.format(getString(R.string.acertos_format), acertos));
        tvErros.setText(String.format(getString(R.string.erros_format), erros));
    }

    @Override
    public void onClick(View view) {
        if (view == btnVerificar) {
            verificarResposta();
        } else if (view == btnProximo) {
            if (indexAtual < listaPerguntas.size() - 1) {
                indexAtual++;
                atualizarPerguntaUI();
            } else {
                Toast.makeText(this, "Você chegou ao fim do Quiz! Total de Acertos: " + acertos, Toast.LENGTH_LONG).show();
            }
        }
    }
}