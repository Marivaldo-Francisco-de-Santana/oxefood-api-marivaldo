package br.edu.ifpe.oxefood.api.episodio;
public class Episodio {
    @Entity 

@Table(name = "Episodio") 

@Getter 

@Setter 

@AllArgsConstructor 

@NoArgsConstructor 

public class Episodio { 

 

    @Id 

    @GeneratedValue(strategy = GenerationType.SEQUENCE) 

    private Long id; 

 

    @Column 

    private String titulo; 

 

    @Column 

    private Integer numeroEpisodio; 

 

    @Column 

    private Integer temporada; 

 

    @Column 

    private Integer duracaoMinutos; 

 

    @Column 

    private LocalDate dataExibicao; 

 


}

classe Episodio 

@ManyToOne  

@JoinColumn(name = "serie_id")  

@JsonIgnoreProperties("episodios")  

private Serie serie;  
//uma Serie tenha uma lista de Episodios; 
//classe Serie 

@OneToMany(mappedBy = "serie")  

@JsonIgnoreProperties("serie")  

private List episodios; 

//Os campos titulo e anoLancamento da classe Serie não podem ser nulos; 

//O campo titulo da classe Serie deve ser único na tabela, ou seja, não pode ser cadastrada uma série com o mesmo titulo de outra que já tenha sido cadastrada antes; 

//Os campos titulo, numeroEpisodio, temporada, duracaoMinutos e dataExibicao da classe Episodio não podem ser nulos; 

//O campo titulo da classe Episodio não pode ter mais que 100 caracteres; 

//classe Serie 

@Column(nullable = false, unique = true)  

private String titulo;  

@Column(nullable = false)  

private Integer anoLancamento; 

classe Episodio 

@Column(nullable = false, length = 100)  

private String titulo;  

@Column(nullable = false)  

private Integer numeroEpisodio;  

@Column(nullable = false)  

private Integer temporada;  

@Column(nullable = false)  

private Integer duracaoMinutos;  

@Column(nullable = false)  

private LocalDate dataExibicao; 


//Os campos titulo, numeroEpisodio, temporada, duracaoMinutos e dataExibicao são obrigatórios; 

//O campo titulo tem que ter no máximo 100 caracteres; 

//O campo temporada deve ser um número com um valor maior que zero; 

//O campo dataExibicao deve ser uma data anterior à data atual. 

@Getter  

@Setter  

@AllArgsConstructor  

@NoArgsConstructor  

public class EpisodioDTO {  

private Long id; 

@NotBlank(message = "O título é obrigatório")  

@Size(max = 100, message = "O título deve ter no máximo 100 caracteres") private String titulo;  


@NotNull(message = "O número do episódio é obrigatório") private Integer numeroEpisodio;  


@NotNull(message = "A temporada é obrigatória")  

@Positive(message = "A temporada deve ser maior que zero")  

private Integer temporada;  


@NotNull(message = "A duração é obrigatória")  

private Integer duracaoMinutos;  

@NotNull(message = "A data de exibição é obrigatória")  

@Past(message = "A data de exibição deve ser anterior à data atual") private LocalDate dataExibicao; } 

//a classe de exceção personalizada EpisodioException (que deve retornar o status HTTP 500 INTERNAL_SERVER_ERROR e conter a constante com a mensagem de erro); 

//o método cadastrar(EpisodioDTO dto) na classe EpisodioService, realizando a validação antes de salvar o registro no banco de dados.

// 1. Implementação da classe EpisodioException: 

 

@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR) 

 

public class EpisodioException extends RuntimeException {  

 

public static final String MSG_DURACAO_MINUTOS = "O episódio deve possuir no mínimo 15 minutos.";  

 

public EpisodioException(String mensagem) { super(mensagem); } } 

 

 

 

 

// 2. Implementação do método cadastrar na classe EpisodioService: 

 

 

@Transactional 

 

public Episodio cadastrar(EpisodioDTO dto) { if (dto.getDuracaoMinutos() < 15) { 

 

       throw new EpisodioException( EpisodioException.MSG_DURACAO_MINUTOS ); 

 

 } Episodio episodio = build(dto); 

 

 episodio.setHabilitado(true); 

 

 return repository.save(episodio);  

 

} 

//acesso público à rota (endpoint) que cadastra uma Serie em SerieController.

@Bean 

public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception { 

 

    http 

        .cors(cors -> cors.configurationSource(corsConfigurationSource())) 

        .csrf(c -> c.disable()) 

        .authorizeHttpRequests(authorize -> authorize 

        .requestMatchers(HttpMethod.POST, "/api/serie").permitAll() 

 

            .anyRequest().authenticated() 

 ) 

        .sessionManagement((session) -> session 

        .sessionCreationPolicy(SessionCreationPolicy.STATELESS) 

        )             

        .authenticationProvider(authenticationProvider) 

        .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class); 

 

    return http.build(); 

}

//Complete o trecho de código JSX abaixo para renderizar dinamicamente as opções de séries no
//<select>, definindo o id da série como valor (value) e o titulo da série como texto exibido ao usuário

<fieldset className="fieldset"> 

    <legend className="fieldset-legend">Série</legend> 

    <select  

        className="select w-full" 

        value={episodio.idSerie} 

        onChange={(e) => setEpisodio({ ...episodio, idSerie: e.target.value })} 

    > 

        <option value="">Selecione ...</option> 

 

                      {listaSerie.map((serie) => (  

                          <option key=(serie.id} value={serie.ide} >

                             {serie.titulo} 

                          </option>  

                      ))} 

        {/* Complete aqui o mapeamento da listaSerie */} 

         

         

         

         

    </select> 

</fieldset> 

//Onde e como o token JWT recebido após o login é armazenado no navegador e anexado às
//requisições feitas pelo Axios?[Quebra da Disposição de Texto] 

//Qual a finalidade do componente ProtectedRoute no arquivo router.jsx e o que ele faz
//caso o usuário tente acessar uma rota protegida sem estar autenticado ou com o token expirado?

//Armazenamento e envio do token: após o login, o token recebido em
//response.data.token é armazenado pelo authenticationService.js no
//navegador, normalmente no localStorage (ou no mecanismo definido no
//projeto). O Axios anexa o token às requisições por meio do cabeçalho 
//Authorization, no formato Bearer token. 

api.interceptors.request.use((config) => { 

    const token = localStorage.getItem("token"); 

 

       if (token) {  

             config.headers.Authorization = `Bearer ${token}`;  

       }  

       return config;  

}); 

 

 

//Finalidade do ProtectedRoute: esse componente protege as rotas que exigem 
//autenticação. Antes de renderizar a página, verifica se existe uma 
//sessão/token válido. Se o usuário não estiver autenticado ou se o token
//estiver expirado, impede o acesso à rota protegida e o redireciona para a 
//tela de login. Comentário: O enunciado não determina qual armazenamento foi 
//adotado no código da aula. localStorage é um exemplo comum; a resposta deve 
//acompanhar exatamente o authenticationService.js do projeto. A expiração deve 
//ser verificada pela lógica de autenticação implementada.

//Seguindo a mesma lógica do exemplo implementado em sala de aula, considere o HTML 
//abaixo do arquivo confirma_cadastro.html:

<p>Olá <span th:text="${nome}"></span></p> 

 

<p>Seu produto foi cadastrado com sucesso.</p> 

 

<p> 

Descrição: 

<span th:text="${descricao}"></span> 

</p> 

 

<p> 

Preço: 

<span th:text="${preco}"></span> 

</p>

//Implemente o método abaixo para enviar e-mail de confirmação 
//para o cadastro do produto no sistema, preenchendo os parâmetros 
//necessários do arquivo confirma_cadastro.html.

public void enviarEmailConfirmacaoProduto( 

 

String nome 

,  

String descricao, 

  

Double preco) { 

 

String assuntoEmail = "Confirmação de cadastro do produto";  

 

Context params = new Context(); 

 

params.setVariable("nome", nome);  

 

params.setVariable("descricao", descricao);  

 

params.setVariable("preco", preco); 

 

this.sendMailTemplate( "confirma_cadastro.html",  

 

emailDestinatario, 

  

assuntoEmail, 

  

params ); 

 

 

 

 

}

/* qual biblioteca utilizamos no projeto do back-end para documentação da API? 

qual a utilidade desta biblioteca? 

dê exemplos de como documentar uma rota em uma classe Controller. */

A biblioteca normalmente utilizada no projeto Spring Boot é Springdoc OpenAPI, que gera a documentação da API e disponibiliza uma interface para visualizar e testar os endpoints.  

A interface Swagger UI costuma ficar disponível em http://localhost:8080/swagger-ui/index.html. 

 

 

@RestController 

 

@RequestMapping("/api/serie")  

@Tag(name = "Séries", description = "Operações relacionadas às séries") public class SerieController { 

 

@PostMapping  

@Operation( summary = "Cadastrar série",  

description = "Cadastra uma nova série no sistema." )  

 

public ResponseEntity cadastrar( @RequestBody SerieDTO dto) {  

 

 

return ResponseEntity.status(HttpStatus.CREATED).build(); } }

/* qual a utilidade deste arquivo em nosso projeto? 

quais serviços normalmente configuramos nele? 

porque ele precisa ser executado no servidor onde realizaremos o deploy da aplicação?*/



/*Utilidade do docker-compose.yml: é o arquivo que define e organiza os serviços/contêineres 
necessários para executar a aplicação, permitindo iniciar os serviços em conjunto. 

 

Serviços normalmente configurados: banco de dados (por exemplo, MySQL), aplicação back-end 
(Spring Boot) e, quando necessário, front-end. Também são configurados portas, variáveis de 
ambiente, volumes e redes. 

 

Por que executar no servidor de deploy: para criar e iniciar no ambiente de produção os 
contêineres e serviços dos quais a aplicação depende, usando as configurações definidas 
no arquivo. Assim, o ambiente do servidor fica preparado para executar a aplicação. */