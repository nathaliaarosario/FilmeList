package br.com.gamelist.gamelist.model;

//Estamos importando alguns atributos como Entity, GeneratedValue, GenerationType, Id
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// @Entity: mostra para o jpa que essa é uma classe que se relaciona com o banco de dados
@Entity
public class Jogo {

    //Mostra para o spring que é um id
    @Id
    //@GeneratedValue: gera o id automaticamente
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;

    // Plataforma em que o jogo pode ser executado.
    private String plataforma;

    // Categoria ou estilo do jogo.
    private String genero;

    // Ano de lançamento do jogo.
    private Integer anoLancamento;

    // Nota atribuída ao jogo.
    private Double nota;

    // Situação do jogo na biblioteca do usuário.
    private String status;

    // Endereço da imagem de capa do jogo.
    private String imagemUrl;

    // Retorna o identificador do jogo.
    public Long getId() {

        return id;

    }

    // Define o identificador do jogo.
    public void setId(Long id) {

        this.id = id;

    }

    // Retorna o título do jogo.
    public String getTitulo() {

        return titulo;

    }

    // Define o título do jogo.
    public void setTitulo(String titulo) {

        this.titulo = titulo;

    }

    // Retorna a plataforma do jogo.
    public String getPlataforma() {

        return plataforma;

    }

    // Define a plataforma do jogo.
    public void setPlataforma(String plataforma) {

        this.plataforma = plataforma;

    }

    // Retorna o gênero do jogo.
    public String getGenero() {

        return genero;

    }

    // Define o gênero do jogo.
    public void setGenero(String genero) {

        this.genero = genero;

    }

    // Retorna o ano de lançamento.
    public Integer getAnoLancamento() {

        return anoLancamento;

    }

    // Define o ano de lançamento.
    public void setAnoLancamento(Integer anoLancamento) {

        this.anoLancamento = anoLancamento;

    }

    // Retorna a nota do jogo.
    public Double getNota() {

        return nota;

    }

    // Define a nota do jogo.
    public void setNota(Double nota) {

        this.nota = nota;

    }

    // Retorna o status do jogo.
    public String getStatus() {

        return status;

    }

    // Define o status do jogo.
    public void setStatus(String status) {

        this.status = status;

    }

    // Retorna a URL da imagem de capa.
    public String getImagemUrl() {

        return imagemUrl;

    }

    // Define a URL da imagem de capa.
    public void setImagemUrl(String imagemUrl) {

        this.imagemUrl = imagemUrl;

    }

}