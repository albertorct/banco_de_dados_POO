import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.table.TableUtils;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositório responsável pelas operações CRUD da entidade Medico.
 *
 * Operações implementadas:
 *  - CREATE  : create(Medico)
 *  - RETRIEVE: loadFromId(int) | loadAll()
 *  - UPDATE  : update(Medico)
 *  - DELETE  : delete(Medico) | deleteById(int)
 */
public class MedicoRepository {

    private static Database database;
    private static Dao<Medico, Integer> dao;

    private List<Medico> loadedMedicos;
    private Medico loadedMedico;

    public MedicoRepository(Database database) {
        MedicoRepository.setDatabase(database);
        this.loadedMedicos = new ArrayList<>();
    }

    public static void setDatabase(Database database) {
        MedicoRepository.database = database;
        try {
            dao = DaoManager.createDao(database.getConnection(), Medico.class);
            TableUtils.createTableIfNotExists(database.getConnection(), Medico.class);
        } catch (SQLException e) {
            System.out.println("Erro ao inicializar o DAO de Medico: " + e);
        }
    }

    // =========================================================================
    // CREATE
    // =========================================================================

    /**
     * Persiste um novo Médico no banco de dados.
     *
     * @param medico objeto a ser salvo
     * @return o próprio objeto salvo (com id preenchido pelo banco)
     */
    public Medico create(Medico medico) {
        try {
            int nrows = dao.create(medico);
            if (nrows == 0) {
                throw new SQLException("Erro: O médico não foi salvo.");
            }
            this.loadedMedico = medico;
            this.loadedMedicos.add(medico);
            System.out.println("[CREATE] Médico salvo: " + medico);
        } catch (SQLException e) {
            System.out.println("Erro ao salvar médico: " + e);
        }
        return medico;
    }

    // =========================================================================
    // RETRIEVE
    // =========================================================================

    /**
     * Busca um Médico pelo seu ID.
     *
     * @param id identificador único gerado pelo banco
     * @return objeto Medico ou null se não encontrado
     */
    public Medico loadFromId(int id) {
        try {
            this.loadedMedico = dao.queryForId(id);
            if (this.loadedMedico != null) {
                System.out.println("[RETRIEVE] Médico encontrado: " + this.loadedMedico);
            } else {
                System.out.println("[RETRIEVE] Nenhum médico com id=" + id);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar médico por id: " + e);
        }
        return this.loadedMedico;
    }

    /**
     * Retorna todos os Médicos cadastrados no banco.
     *
     * @return lista de objetos Medico
     */
    public List<Medico> loadAll() {
        try {
            this.loadedMedicos = dao.queryForAll();
            System.out.println("[RETRIEVE] Total de médicos: " + this.loadedMedicos.size());
            for (Medico m : this.loadedMedicos) {
                System.out.println("  -> " + m);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar médicos: " + e);
        }
        return this.loadedMedicos;
    }

    // =========================================================================
    // UPDATE
    // =========================================================================

    /**
     * Atualiza os dados de um Médico já existente no banco.
     * O objeto deve ter um id válido (já persistido via create).
     *
     * @param medico objeto com os dados atualizados
     * @return true se a atualização foi bem-sucedida
     */
    public boolean update(Medico medico) {
        try {
            int nrows = dao.update(medico);
            if (nrows > 0) {
                System.out.println("[UPDATE] Médico atualizado: " + medico);
                return true;
            } else {
                System.out.println("[UPDATE] Nenhuma linha afetada para id=" + medico.getId());
            }
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar médico: " + e);
        }
        return false;
    }

    // =========================================================================
    // DELETE
    // =========================================================================

    /**
     * Remove um Médico do banco de dados pelo objeto.
     *
     * @param medico objeto a ser removido
     * @return true se a remoção foi bem-sucedida
     */
    public boolean delete(Medico medico) {
        try {
            int nrows = dao.delete(medico);
            if (nrows > 0) {
                System.out.println("[DELETE] Médico removido: " + medico);
                this.loadedMedicos.remove(medico);
                return true;
            } else {
                System.out.println("[DELETE] Nenhuma linha removida para id=" + medico.getId());
            }
        } catch (SQLException e) {
            System.out.println("Erro ao deletar médico: " + e);
        }
        return false;
    }

    /**
     * Remove um Médico do banco de dados pelo ID.
     *
     * @param id identificador do médico a ser removido
     * @return true se a remoção foi bem-sucedida
     */
    public boolean deleteById(int id) {
        try {
            int nrows = dao.deleteById(id);
            if (nrows > 0) {
                System.out.println("[DELETE] Médico com id=" + id + " removido.");
                return true;
            } else {
                System.out.println("[DELETE] Nenhum médico com id=" + id + " encontrado.");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao deletar médico por id: " + e);
        }
        return false;
    }
}
