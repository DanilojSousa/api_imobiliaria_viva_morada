package br.com.tecnologia.sistema.pessoa.enums;

public enum SituacaoEnum {
    ATIVO(1L),
    INATIVO(2L);

    private final Long codigo;

    SituacaoEnum(Long codigo) {
        this.codigo = codigo;
    }

    public Long getCodigo() {
        return codigo;
    }

    public static SituacaoEnum fromCodigo(Long codigo) {
        for (SituacaoEnum s : values()) {
            if (s.codigo.equals(codigo)) {
                return s;
            }
        }
        throw new IllegalArgumentException("Código de situação inválido: " + codigo);
    }
}
