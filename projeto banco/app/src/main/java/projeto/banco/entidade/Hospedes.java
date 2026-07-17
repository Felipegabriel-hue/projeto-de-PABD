package acesso.modelo.entidade;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Hospedes {

    private int id;
    private String nome;
    private String email;
    private String cpf;
    private String telefone;
    private String endereco;
    private String data_nascimento;

}