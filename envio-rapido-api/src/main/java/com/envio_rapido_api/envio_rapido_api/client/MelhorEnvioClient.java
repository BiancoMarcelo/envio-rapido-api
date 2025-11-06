package com.envio_rapido_api.envio_rapido_api.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MelhorEnvioClient {

    public List<MelhorEnvioResponse> calcularFrete(MelhorEnvioRequest request) throws Exception {

        String url = "https://sandbox.melhorenvio.com.br/api/v2/me/shipment/calculate";

        RestTemplate restTemplate = new RestTemplate();
        ObjectMapper mapper = new ObjectMapper();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "eyJ0eXAiOiJKV1QiLCJhbGciOiJSUzI1NiJ9.eyJhdWQiOiI5NTYiLCJqdGkiOiI2NmY2OTI3ZGQ5MzBhODM3Y2Y0YjEyMDlkZmMxODBlZGUwZDgxMjZkMDhmMDFjNjAzYmY3NmE5ZGJkYzgxNDZlODMwYTFlYTliNmY5NmE2NCIsImlhdCI6MTc2MjQ0MDYxMS4wMDM5ODgsIm5iZiI6MTc2MjQ0MDYxMS4wMDM5OSwiZXhwIjoxNzkzOTc2NjEwLjk5MzM4OSwic3ViIjoiYTA0YjAzNTAtMTBmMy00MmVmLTkwNjUtY2NmY2ZlNTAwNmIzIiwic2NvcGVzIjpbImNhcnQtcmVhZCIsImNhcnQtd3JpdGUiLCJjb21wYW5pZXMtcmVhZCIsImNvbXBhbmllcy13cml0ZSIsImNvdXBvbnMtcmVhZCIsImNvdXBvbnMtd3JpdGUiLCJub3RpZmljYXRpb25zLXJlYWQiLCJvcmRlcnMtcmVhZCIsInByb2R1Y3RzLXJlYWQiLCJwcm9kdWN0cy1kZXN0cm95IiwicHJvZHVjdHMtd3JpdGUiLCJwdXJjaGFzZXMtcmVhZCIsInNoaXBwaW5nLWNhbGN1bGF0ZSIsInNoaXBwaW5nLWNhbmNlbCIsInNoaXBwaW5nLWNoZWNrb3V0Iiwic2hpcHBpbmctY29tcGFuaWVzIiwic2hpcHBpbmctZ2VuZXJhdGUiLCJzaGlwcGluZy1wcmV2aWV3Iiwic2hpcHBpbmctcHJpbnQiLCJzaGlwcGluZy1zaGFyZSIsInNoaXBwaW5nLXRyYWNraW5nIiwiZWNvbW1lcmNlLXNoaXBwaW5nIiwidHJhbnNhY3Rpb25zLXJlYWQiLCJ1c2Vycy1yZWFkIiwidXNlcnMtd3JpdGUiLCJ3ZWJob29rcy1yZWFkIiwid2ViaG9va3Mtd3JpdGUiLCJ3ZWJob29rcy1kZWxldGUiLCJ0ZGVhbGVyLXdlYmhvb2siXX0.QXIeZetK_u88tcG8KvC3hIIZroeZ71k6-ebGPEds-VN7PB8VO2-Oh0U84g4rSfAoaXdI4hiiB196IWWxR6eKq2ApFfgotjG3NvonAtZNisEXYOsPdQhpCXtIAS278etrmiXbNOipZNUIzjBhxoA50VaqaqVB1cCTUuLNC_BnGAEtrBb71k8qZB0RUyrquSYEasHYwSMOYbXl8vZhIB9_wb2q5IMWXjvEqnbl6iZsTebBZMAiuHBliLwjefQDLdeCFe76b9iUOsIR50q7zgD_775oab8DGlmXEHtP8c_dti2gSKq29TLBMXHfnQTfU5ggz04U8j1cRJPGWBHmUUsJ3NLH46WAmOIokpBMiGwHmcQ9MRJ3jqqb8Gn7w7TIQMbQpgckNT3MnfEZQOR1Pwf8FYbPa-Avbn-fzpyZQhmfGBvOqMficBEd9zJodTglC_7z7Q7GG9LxdLcM9El1yRf1_5sEqnBbsmiW1ubNqI7Wwq_k9MtevaiUdvG3kOnHRgYehELewddWJsVMiBBV5untDVb6npYv0r8R3RcAg_sIN96_HPPoDX4ii7NH2rSKI1HstGX7AuNR-qSQCmBlbQnw78NieyXQCQ2z1ivV0rutcnYZPG9h1LVtlKVURJM3EA32TuG2AlwcSUOaLre8j1FkhqOm7Y9FEsDHtHcGEt517zI");

        HttpEntity<String> entity = new HttpEntity<>(mapper.writeValueAsString(request), headers);
        ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);

        List<MelhorEnvioResponse> resposta = mapper.readValue(
                response.getBody(),
                mapper.getTypeFactory().constructCollectionType(List.class, MelhorEnvioResponse.class)
        );

        System.out.println("\nFretes disponíveis:");
        for (MelhorEnvioResponse r : resposta) {
            System.out.println(
                    "Serviço: " + r.getName() +
                    " | Empresa: " + r.getCompany().getName() +
                    " | Preço: " + r.getCurrency() + r.getPrice() +
                    " | Prazo: " + r.getDelivery_time() + " dias úteis"
            );
        }

        return resposta;
    }
}
