package br.edu.ifpe.oxefood.api.curso;

public class Curso {
    @Entity 

@Table(name = "Curso") 

@Getter 

@Setter 

@AllArgsConstructor 

@NoArgsConstructor 

public class Curso { 

 

    @Id 

    @GeneratedValue(strategy = GenerationType.SEQUENCE) 

    private Long id; 

 

    @Column 

    private String nome; 

 

    @Column 

    private String ementa; 

 

    @Column 

    private Integer anoCriacao;
}

//uma Aula tenha relação com um Curso; 

@JsonIgnore 
@OneToMany(mappedBy = "curso") 
private List<Aula> aulas = new ArrayList<>(); 

//um Curso tenha uma lista de Aulas; 

@ManyToOne 
@JoinColumn(name = "curso_id") 
private Curso curso;

/*Os campos nome e anoCriacao da classe Curso não podem ser nulos; 

O campo nome da classe Curso deve ser único na tabela, ou seja, não pode ser 
cadastrada um curso com o mesmo nome de outro que já tenha sido cadastrado antes; 

Os campos titulo, ordemAula, modulo, cargaHorariaMinutos e dataPublicacao da 
classe Aula não podem ser nulos; 

O campo titulo da classe Aula não pode ter mais que 50 caracteres;*/

Na classe Curso: 

 

@Column(nullable = false, unique = true) 
private String nome; 
 
@Column(nullable = false) 
private Integer anoCriacao; 

//Na classe Aula: 

@Column(nullable = false, length = 50) 
private String titulo; 
 
@Column(nullable = false) 
private Integer ordemAula; 
 
@Column(nullable = false) 
private Integer modulo; 
 
@Column(nullable = false) 
private Integer cargaHorariaMinutos; 
 
@Column(nullable = false) 
private LocalDate dataPublicacao; 

/*Os campos titulo, ordemAula, modulo, cargaHorariaMinutos e dataPublicacao são obrigatórios; 

O campo titulo tem que ter no máximo 120 caracteres; 

O campo ordemAula deve ser um número com um valor maior que zero; 

O campo dataPublicacao deve ser uma data posterior à data atual. */

@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
public class AulaDTO { 
    @NotBlank 
    @Size(max = 120) 
    private String titulo; 
    @NotNull 
    @Positive 
    private Integer ordemAula; 
    @NotNull 
    private Integer modulo; 
    @NotNull 
    private Integer cargaHorariaMinutos; 
    @NotNull 
    @Future 
    private LocalDate dataPublicacao; 
    private Long idCurso; 


}

/*a classe de exceção personalizada AulaException (que deve retornar o status HTTP 500 
    INTERNAL_SERVER_ERROR e conter a constante com a mensagem de erro); 

o método cadastrar(AulaDTO dto) na classe AulaService, realizando a validação antes de 
salvar o registro no banco de dados.*/

// 1. Implementação da classe AulaException: 

 

@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR) 
public class AulaException extends RuntimeException { 
    public static final String MSG_CARGA_HORARIA = 
        "A carga horária da aula não pode ser superior a 180 minutos."; 
 
    public AulaException(String mensagem) { 
        super(mensagem); 
    } 
}

// 2. Implementação do método cadastrar na classe AulaService: 

 

@Transactional 
public Aula cadastrar(AulaDTO dto) { 
    if (dto.getCargaHorariaMinutos() > 180) { 
        throw new AulaException(AulaException.MSG_CARGA_HORARIA); 
    } 
    Aula aula = new Aula(); 
    aula.setTitulo(dto.getTitulo()); 
    aula.setOrdemAula(dto.getOrdemAula()); 
    aula.setModulo(dto.getModulo()); 
    aula.setCargaHorariaMinutos(dto.getCargaHorariaMinutos()); 
    aula.setDataPublicacao(dto.getDataPublicacao()); 
    aula.setCurso(cursoRepository.findById(dto.getIdCurso()).orElseThrow()); 
    return aulaRepository.save(aula); 
}

//acesso público à rota (endpoint) que consulta todos os cursos em CursoController.

@Bean 

public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception { 

 

    http 

        .cors(cors -> cors.configurationSource(corsConfigurationSource())) 

        .csrf(c -> c.disable()) 

        .authorizeHttpRequests(authorize -> authorize 

//.requestMatchers(HttpMethod.GET, "/api/curso").permitAll() está linha foi emplementada.
.requestMatchers(HttpMethod.GET, "/api/curso").permitAll() 

 

            .anyRequest().authenticated()
             ) 

        .sessionManagement((session) -> session 

        .sessionCreationPolicy(SessionCreationPolicy.STATELESS) 

        )             

        .authenticationProvider(authenticationProvider) 

        .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class); 


    return http.build(); 

}

/*Seguindo a mesma lógica, imagine que você está desenvolvendo a tela de cadastro 
de uma Aula (AulaForm.jsx) e precisa exibir um campo <select> com todos os Cursos 
cadastrados no banco, armazenados no estado listaCurso. Complete o trecho de código 
JSX abaixo para renderizar dinamicamente as opções de cursos no <select>, definindo o 
id do curso como valor (value)
 e o nome do curso como texto exibido ao usuário*/

 <fieldset className="fieldset"> 

    <legend className="fieldset-legend">Curso</legend> 

    <select  

        className="select w-full" 

        value={aula.idCurso} 

        onChange={(e) => setAula({ ...aula, idCurso: e.target.value })} 

    > 

        <option value="">Selecione ...</option> 

               /* {listaCurso.map((curso) => ( 
              <option key={curso.id} value={curso.id}> 
                     {curso.nome} 
              </option> 
))} */ toda essas linha de cima foi emplementada.

        {listaCurso.map((curso) => ( 
              <option key={curso.id} value={curso.id}> 
                     {curso.nome} 
              </option> 
))} 

    </select> 

</fieldset> 

/*Por que precisamos chamar a função setupAxiosInterceptors() dentro do componente 
principal App.jsx quando o usuário recarrega a página no navegador? 


O que a função logout() do arquivo authenticationService.js precisa limpar para 
encerrar a sessão do usuário no front-end?*/

/*Os interceptors do Axios ficam na memória e se perdem ao recarregar a página, mas o 
token continua salvo no navegador. Chamar setupAxiosInterceptors() no App.jsx faz as 
requisições voltarem a enviar o cabeçalho Authorization. 

A função logout() deve remover o token e os dados do usuário do localStorage (ou sessionStorage) 
e retirar o cabeçalho ou interceptor do Axios.*/

<p>Olá <span th:text="${nomeAluno}"></span></p> 

<p>Sua matrícula foi confirmada com sucesso.</p> 

<p> 

Curso: <span th:text="${nomeCurso}"></span> 

</p> 

<p> 

Turno: <span th:text="${turno}"></span> 

</p>

/*Implemente o método abaixo para enviar e-mail de confirmação de matrícula para o 
e-mail do aluno (emailAluno), preenchendo os parâmetros necessários 
do arquivo confirma_matricula.html. */

public void 

enviarEmailConfirmacaoMatricula( 

String emailAluno,  

String nomeAluno,  

String nomeCurso,  

String turno) { 

 

try { 
        Context context = new Context(); 
        context.setVariable("nomeAluno", nomeAluno); 
        context.setVariable("nomeCurso", nomeCurso); 
        context.setVariable("turno", turno); 
        String html = templateEngine.process("confirma_matricula", context); 
 
        MimeMessage mensagem = mailSender.createMimeMessage(); 
        MimeMessageHelper helper = new MimeMessageHelper(mensagem, true, "UTF-8"); 
        helper.setTo(emailAluno); 
        helper.setSubject("Confirmação de matrícula"); 
        helper.setText(html, true); 
        mailSender.send(mensagem); 
    } catch (MessagingException e) { 
        throw new RuntimeException("Erro ao enviar e-mail", e); 
    } 
}

/*qual dependência (ou biblioteca) adicionamos no pom.xml para gerar a documentação da API 
e qual URL acessamos no navegador para visualizar a interface interativa? 

para que servem as anotações @Tag e @Operation em uma classe Controller? 
Dê um exemplo prático de uso em uma rota.*/

• Dependência: springdoc-openapi-starter-webmvc-ui. Interface interativa: 

 

 http://localhost:8080/swagger-ui/index.html 

 
• @Tag agrupa e descreve as rotas de um Controller; @Operation descreve uma rota 

 específica. Exemplo:

@Tag(name = "Cursos", description = "Gerenciamento de cursos") 
public class CursoController { 
    @Operation(summary = "Listar cursos") 
    @GetMapping 
    public List<Curso> listarTodos() { 
        return cursoService.listarTodos(); 
    } 
} 

/*qual a finalidade de criarmos o arquivo .env na raiz do projeto 
back-end e por que devemos adicioná-lo ao .gitignore?  

qual a utilidade de versionarmos um arquivo .env.template no repositório Git? 

quais comandos executamos no servidor para subir o banco de dados com Docker e 
iniciar a aplicação back-end Spring Boot? */

• O .env guarda as configurações do ambiente (senhas, dados do banco, chave JWT). 
Vai no .gitignore para que esses segredos não sejam publicados no repositório. 

• O .env.template mostra quais variáveis precisam ser preenchidas, sem os valores reais. 

• Comandos no servidor: 

docker compose up –d 

mvnw.cmd spring-boot:run