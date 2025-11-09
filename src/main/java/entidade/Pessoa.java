package entidade;

	import javax.persistence.*;

	@Entity
	@NamedQueries({
	    @NamedQuery(name = "Pessoa.listarTodos", query = "SELECT p FROM Pessoa p"),
	    @NamedQuery(name = "Pessoa.filtrarPorIdade", query = "SELECT p FROM Pessoa p WHERE p.idade > :idade")
	})
	public class Pessoa {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer id;

	    @Column(nullable = false)
	    private String nome;

	    @Column(nullable = false)
	    private Integer idade;

	    public Pessoa() {
	    }

	    public Integer getId() {
	        return id;
	    }

	    public void setId(Integer id) {
	        this.id = id;
	    }

	    public String getNome() {
	        return nome;
	    }

	    public void setNome(String nome) {
	        this.nome = nome;
	    }

	    public Integer getIdade() {
	        return idade;
	    }

	    public void setIdade(Integer idade) {
	        this.idade = idade;
	    }
	}