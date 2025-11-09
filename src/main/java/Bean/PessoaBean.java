package Bean;

import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.io.Serializable;

import br.com.gabriel.dao.PessoaDAO;
import br.com.gabriel.model.Pessoa;

@ManagedBean(name = "pessoaBean")
@ViewScoped
public class PessoaBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private Pessoa pessoa;
    private List<Pessoa> pessoas;
    private Integer filtroIdade;

    private PessoaDAO dao;

    @PostConstruct
    public void init() {
        pessoa = new Pessoa();
        dao = new PessoaDAO();
        pessoas = dao.listarTodos();
    }

    public void salvar() {
        dao.salvar(pessoa);
        pessoa = new Pessoa();
        pessoas = dao.listarTodos();
    }

    public void filtrarPorIdade() {
        if (filtroIdade == null) {
            pessoas = dao.listarTodos();
        } else {
            pessoas = dao.filtrarPorIdade(filtroIdade);
        }
    }

    // Getters e setters
    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }

    public List<Pessoa> getPessoas() {
        return pessoas;
    }

    public void setPessoas(List<Pessoa> pessoas) {
        this.pessoas = pessoas;
    }

    public Integer getFiltroIdade() {
        return filtroIdade;
    }

    public void setFiltroIdade(Integer filtroIdade) {
        this.filtroIdade = filtroIdade;
    }
}