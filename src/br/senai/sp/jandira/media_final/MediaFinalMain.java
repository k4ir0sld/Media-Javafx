package br.senai.sp.jandira.media_final;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MediaFinalMain extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        // Determinar o tamanho do stage (tela/janela)
        stage.setWidth(750);
        stage.setHeight(600);


        // Determinar o título do stage (tela/janela)
        stage.setTitle("Média Final");


        //Painel Raiz (root)
        BorderPane root = new BorderPane();

        Label labelTitulo = new Label();
        labelTitulo.setText("Escola \"Prof. Vicente Amato\"");


        //Formatação do texto da label
        labelTitulo.setStyle("-fx-text-fill: #005aff; -fx-font-size:32; -fx-font-weight: bold;");
        labelTitulo.setPadding(new Insets(10, 0, 10, 10 ));


        // Painel Formulário
        VBox painelFormulario = new VBox();
        painelFormulario.setPadding(new Insets(0, 0, 10, 10));
        Label labelNomeAluno = new Label("Nome do Aluno:");
        Label labelNota1 = new Label("Nota 1:");
        Label labelNota2 = new Label("Nota 2:");
        Label labelNota3 = new Label("Nota 3:");
        Label labelNota4 = new Label("Nota 4:");

        TextField textFieldNomeAluno = new TextField();
        TextField textFieldNota1 = new TextField();
        TextField textFieldNota2 = new TextField();
        TextField textFieldNota3 = new TextField();
        TextField textFieldNota4 = new TextField();
        painelFormulario.getChildren().addAll(
                labelNomeAluno, textFieldNomeAluno,
                labelNota1, textFieldNota1,
                labelNota2, textFieldNota2,
                labelNota3, textFieldNota3,
                labelNota4, textFieldNota4
        );


        // Painel de resultados - Parte de baixo
        VBox painelResultado = new VBox();
        painelResultado.setPadding(new Insets(0, 0, 10, 10));
        Label labelAluno = new Label("Nome do Aluno:");
        Label labelMediaFinal = new Label("Médial Final:");
        Label labelSituacao = new Label("Situção:");
        painelResultado.getChildren().addAll(labelAluno, labelMediaFinal, labelSituacao);


        // Painel de botões
        VBox painelDeBotões = new VBox();
        painelDeBotões.setPadding(new Insets(0, 10, 10, 0));
        painelDeBotões.setSpacing(10);
        Button buttonCalcularMedia = new Button("Calcular média");
        buttonCalcularMedia.setPrefWidth(150);
        Button buttonLimpar = new Button("Limpar");
        buttonLimpar.setPrefWidth(150);
        Button buttonSair = new Button("Sair");
        buttonSair.setPrefWidth(150);
        painelDeBotões.getChildren().addAll(buttonCalcularMedia, buttonLimpar, buttonSair);


        root.setTop(labelTitulo);
        root.setLeft(painelFormulario);
        root.setRight(painelDeBotões);
        root.setBottom(painelResultado);


        Scene scene = new Scene(root);

        stage.setScene(scene);


        // Mostrar o stage (tela/janela)
        stage.show();


        // Eventos de clique dos botões
        buttonCalcularMedia.addEventHandler();

    }
}
