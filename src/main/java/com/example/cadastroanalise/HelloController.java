package com.example.cadastroanalise;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class HelloController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtIdade;

    @FXML
    private ComboBox<String> cbSexo;

    @FXML
    private CheckBox chkEsportes;

    @FXML
    private Label lblResultado;

    @FXML
    public void initialize() {
        cbSexo.getItems().addAll("Masculino", "Feminino");
    }

    @FXML
    protected void onAnalisarClick() {

        String nome = txtNome.getText();
        int idade;
        try {
            idade = Integer.parseInt(txtIdade.getText());
        } catch (Exception e) {
            lblResultado.setText("Idade inválida!");
            return;
        }

        String sexo = cbSexo.getValue();
        boolean gostaEsportes = chkEsportes.isSelected();

        String resumo = String.format(
                "%s, %d anos, do sexo %s, %sgosta de esportes.",
                nome,
                idade,
                sexo.toLowerCase(),
                gostaEsportes ? "" : "não "
        );

        String maioridade = idade < 18 ? "Menor de idade." : "Maior de idade.";

        lblResultado.setText(resumo + "\n" + maioridade);
    }
}