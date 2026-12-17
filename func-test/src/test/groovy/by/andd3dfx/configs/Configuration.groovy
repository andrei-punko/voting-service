package by.andd3dfx.configs

import by.andd3dfx.model.Candidate
import groovyx.net.http.RESTClient

class Configuration {

    public static final String votingServiceHost = "localhost"
    public static final String votingServiceUrl = "http://$votingServiceHost:8090"
    public static final RESTClient votingServiceRestClient = new RESTClient(votingServiceUrl)

    public static final expectedCandidates = [
            new Candidate('1', "Рыжков Алексей"),
            new Candidate('2', "Тулегенов Арман"),
            new Candidate('3', "Зайцев Дмитрий"),
            new Candidate('4', "Добренко Павел")
    ]
}
