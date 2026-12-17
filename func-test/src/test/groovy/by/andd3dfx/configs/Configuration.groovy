package by.andd3dfx.configs

import by.andd3dfx.model.Candidate
import groovyx.net.http.RESTClient

class Configuration {

    public static final String votingServiceHost = "localhost"
    public static final String votingServiceUrl = "http://$votingServiceHost:8090"
    public static final RESTClient votingServiceRestClient = new RESTClient(votingServiceUrl)

    public static final expectedCandidates = [
            new Candidate('1', "\u0420\u044b\u0436\u043a\u043e\u0432 \u0410\u043b\u0435\u043a\u0441\u0435\u0439"),
            new Candidate('2', "\u0422\u0443\u043b\u0435\u0433\u0435\u043d\u043e\u0432 \u0410\u0440\u043c\u0430\u043d"),
            new Candidate('3', "\u0417\u0430\u0439\u0446\u0435\u0432 \u0414\u043c\u0438\u0442\u0440\u0438\u0439"),
            new Candidate('4', "\u0414\u043e\u0431\u0440\u0435\u043d\u043a\u043e \u041f\u0430\u0432\u0435\u043b")
    ]
}
