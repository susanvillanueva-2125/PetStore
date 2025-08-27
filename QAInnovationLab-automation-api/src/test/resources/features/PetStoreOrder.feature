Feature: Order PetStore

  @test1
  Scenario Outline: Crear order
    When creo el order con id <id>, petId <petId>, quantity <quantity>, shipDate "<shipDate>", status "<status>", complete "<complete>"
    Then el codigo de respuesta de order es <statusCode>
    And el id es <id>

    Examples:
      | id  | petId | quantity | shipDate                     | status  | complete | statusCode |
      | 500 | 10    | 1        | 2025-08-27T02:48:01.356Z     | placed  | true     | 200        |
      | 501 | 12    | 2        | 2025-08-27T02:50:00.000Z     | placed  | true     | 200        |
      | 502 | 13    | 1        | 2025-08-27T03:00:00.000Z     | placed  | false    | 200        |
      | 503 | 14    | 5        | 2025-08-27T03:15:30.000Z     | placed  | true     | 200        |
      | 504 | 15    | 3        | 2025-08-27T04:00:00.000Z     | placed  | true     | 200        |

  @test2
  Scenario Outline: Consultar Order por ID
    Given defino la URL "https://petstore.swagger.io/v2/store"
    When consulto la order de ID <idOrder>
    And valido el codigo de respuesta de la order sea <StatusCodeEsperado>
    And valido el id de la order sea <idOrder>
    Examples:
      | idOrder   | StatusCodeEsperado |
      | 1         | 200                |
      | 2         | 200                |

