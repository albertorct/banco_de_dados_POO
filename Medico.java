import com.j256.ormlite.table.DatabaseTable;
import com.j256.ormlite.field.DatabaseField;

/**
 * Modelo que representa um Médico no sistema hospitalar.
 * Mapeado para a tabela "Médicos" via ORMLite.
 */
@DatabaseTable(tableName = "Médicos")
public class Medico extends Usuario {

    @DatabaseField
    private String especialidade;

    @DatabaseField
    private String senha;

    /** Construtor vazio obrigatório para o ORMLite */
    public Medico() {
        super(null, null, 0);
    }

    public Medico(String nome, String CPF, String especialidade, String senha) {
        super(nome, CPF, 0);
        this.especialidade = especialidade;
        this.senha = senha;
    }

    public String getEspecialidade() { return especialidade; }
    public String getSenha()         { return senha; }

    public void setNome(String nome)                   { this.nome = nome; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public void setSenha(String senha)                 { this.senha = senha; }

    @Override
    public String toString() {
        return "Medico{id=" + id + ", nome='" + nome + "', CPF='" + CPF +
               "', especialidade='" + especialidade + "'}";
    }
}
