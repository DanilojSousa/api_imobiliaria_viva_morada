package br.com.tecnologia.sistema.util;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class Uint8ArrayDeserializer  extends JsonDeserializer<byte[]> {

    @Override
    public byte[] deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        // Verifica o tipo do token JSON
        if (p.isExpectedStartArrayToken()) {
            // Caso o JSON seja um array de números, processa normalmente
            int[] intArray = p.readValueAs(int[].class);
            return convertIntArrayToByteArray(intArray);
        } else if (p.currentToken() == JsonToken.START_OBJECT) {
            // Caso o JSON seja um objeto (exemplo de Uint8Array do Angular)
            Map<String, Object> map = p.readValueAs(Map.class);

            // Extrai os valores (que devem ser o array de bytes)
            if (map.containsKey("buffer")) {
                // Exemplo: Uint8Array pode serializar como {buffer: [...]}
                List<Integer> buffer = (List<Integer>) map.get("buffer");
                return convertIntListToByteArray(buffer);
            } else {
                throw new IOException("Formato inesperado para Uint8Array.");
            }
        }

        throw new IOException("Formato JSON não suportado.");
    }

    // Converte um array de int para byte[]
    private byte[] convertIntArrayToByteArray(int[] intArray) {
        byte[] byteArray = new byte[intArray.length];
        for (int i = 0; i < intArray.length; i++) {
            byteArray[i] = (byte) intArray[i];
        }
        return byteArray;
    }

    // Converte uma lista de Integer para byte[]
    private byte[] convertIntListToByteArray(List<Integer> intList) {
        byte[] byteArray = new byte[intList.size()];
        for (int i = 0; i < intList.size(); i++) {
            byteArray[i] = intList.get(i).byteValue();
        }
        return byteArray;
    }

}
