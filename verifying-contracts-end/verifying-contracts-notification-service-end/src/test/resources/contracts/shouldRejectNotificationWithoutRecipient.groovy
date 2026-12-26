import sh.stubborn.contract.spec.Contract

Contract.make {
    description "should reject a notification without a recipient"
    request {
        method POST()
        url "/notification/send"
        headers {
            contentType applicationJson()
        }
        body(
            sender: "tasks@baeldung.com",
            subject: "Task assigned",
            content: "Task 2 in Campaign 1 has a new assignee."
        )
    }
    response {
        status BAD_REQUEST()
    }
}
