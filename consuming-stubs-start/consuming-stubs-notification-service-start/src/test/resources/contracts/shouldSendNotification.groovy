import sh.stubborn.contract.spec.Contract

Contract.make {
    description "should send a notification"
    request {
        method POST()
        url "/notification/send"
        headers {
            contentType applicationJson()
        }
        body(
            sender: "tasks@baeldung.com",
            recipient: "team@baeldung.com",
            subject: "Task completed",
            content: "Task 1 in Campaign 1 is now done."
        )
    }
    response {
        status OK()
        headers {
            contentType applicationJson()
        }
        body(
            recipient: "team@baeldung.com",
            subject: "Task completed"
        )
    }
}
