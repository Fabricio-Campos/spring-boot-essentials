package br.com.campos.spring_boot_essentials.database.model;

import lombok.*;
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ProdutoEntity {
    private  Integer id;
    private  String nome;
    private  Integer preco;
    private  Integer quantidade;

}
