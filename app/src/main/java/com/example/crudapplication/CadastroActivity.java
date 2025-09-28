package com.example.crudapplication;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import static android.content.Context.*;
import static android.database.sqlite.SQLiteDatabase.openOrCreateDatabase;

public class CadastroActivity extends AppCompatActivity {
    EditText editTextNome;
    Button botao;
    SQLiteDatabase bancoDados;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        editTextNome = (EditText) editTextNome.findViewById(R.id.editTextNome);
        botao = (Button) editTextNome.findViewById(R.id.buttonAlterar);

        botao.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cadastrar();
            }
        });
    }

    private void setContentView(int activityCadastro) {

    }

    public void cadastrar(){
        if(!TextUtils.isEmpty(editTextNome.getText().toString())){
            try{
                bancoDados = openOrCreateDatabase("crudapp",  null);
                String sql = "INSERT INTO coisa (nome) VALUES (?)";
                SQLiteStatement stmt = bancoDados.compileStatement(sql);
                stmt.bindString(1,editTextNome.getText().toString());
                stmt.executeInsert();

            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }

}