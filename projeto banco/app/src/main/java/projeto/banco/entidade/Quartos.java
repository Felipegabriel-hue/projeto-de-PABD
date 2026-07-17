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
public class Quartos {

    private int id;
    private int numero;
    private int capacidade;
    private String status;
    private String valor_diaria;
    
}