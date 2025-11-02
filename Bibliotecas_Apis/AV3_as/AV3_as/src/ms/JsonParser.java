package ms;


import org.json.JSONArray;
import org.json.JSONObject;

import Entidades_Model.EntidadeEstudante;
import Entidades_Model.EntidadeDisciplina;
import Entidades_Model.EntidadeLivro;

import java.util.ArrayList;
import java.util.List;

public class JsonParser {
    public List<EntidadeEstudante> parse(String responseBody) {
        JSONArray alunosArray = new JSONArray(responseBody);
        List<EntidadeEstudante> entidadeEstudantes = new ArrayList<>();
        for (int i = 0; i < alunosArray.length(); i++) {
            JSONObject alunoObj = alunosArray.getJSONObject(i);
            EntidadeEstudante entidadeEstudante = new EntidadeEstudante(
                    alunoObj.getInt("id"),
                    alunoObj.getString("nome"),
                    alunoObj.getString("curso"),
                    alunoObj.getString("modalidade"),
                    alunoObj.getString("status")
            );
            entidadeEstudantes.add(entidadeEstudante);
        }
        return entidadeEstudantes;
    }

    public List<EntidadeDisciplina> parse2(String responseBody) {

        JSONArray disciplinasArray = new JSONArray(responseBody);
        List<EntidadeDisciplina> entidadeDisciplinas = new ArrayList<>();

        for (int i = 0; i < disciplinasArray.length(); i++) {
            JSONObject disciplinasObj = disciplinasArray.getJSONObject(i);
            EntidadeDisciplina entidadeDisciplina = new EntidadeDisciplina(
                    disciplinasObj.getInt("id"),
                    disciplinasObj.getString("curso"),
                    disciplinasObj.getString("nome")
            );
            entidadeDisciplinas.add(entidadeDisciplina);
        }

        return entidadeDisciplinas;
    }

    public List<EntidadeLivro> parse3(String responseBody) {
        JSONArray livrosArray = new JSONArray(responseBody);
        List<EntidadeLivro> entidadeLivros = new ArrayList<>();

        for (int i = 0; i < livrosArray.length(); i++) {
            JSONObject livrosObj = livrosArray.getJSONObject(i);

            // Verifica se a chave "titulo" existe
            if (!livrosObj.has("titulo")) {
                System.err.println("Erro: chave 'titulo' não encontrada no objeto JSON: " + livrosObj.toString());
                continue; // Pula este objeto e continua com o próximo
            }

            boolean disponivel = true;

            if(!livrosObj.get("status").equals("null")){
                disponivel = false;
            }


            EntidadeLivro entidadeLivro = new EntidadeLivro(
                    livrosObj.getInt("id"),
                    livrosObj.getString("titulo"),
                    livrosObj.getString("autor"),
                    livrosObj.getInt("ano"),
                    disponivel
            );
            entidadeLivros.add(entidadeLivro);
        }

        return entidadeLivros;
    }


}
