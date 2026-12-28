package br.com.campos.spring_boot_essentials.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ProdutoDto {

    private  String nome;
    private  Integer preco;
    private  Integer quantidade;

}
