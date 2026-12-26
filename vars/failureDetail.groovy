// Red "FAILURE DETAIL" section bar + the specific reason text. reason should come from
// env.FAILURE_REASON, set by the stage that actually failed (see each Jenkinsfile's
// per-stage post{failure{}} blocks) - env.STAGE_NAME alone is unreliable inside parallel
// blocks and never explains WHAT kind of failure it was (quality gate vs scan-execution
// error vs docker push, etc).
def call(String reason) {
    return """${sectionHeader('Failure detail', '#D93025')}
<p>${reason}</p>"""
}
