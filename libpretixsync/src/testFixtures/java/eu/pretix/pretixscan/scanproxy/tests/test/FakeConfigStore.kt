package eu.pretix.pretixscan.scanproxy.tests.test

import eu.pretix.libpretixsync.config.ConfigStore
import eu.pretix.libpretixsync.api.PretixApi
import org.json.JSONObject

class FakeConfigStore(var organizer_slug: String = "demo", var event_slug: String = "demo") : ConfigStore {
    private var last_download: Long = 0
    private var last_sync: Long = 0
    private var last_cleanup: Long = 0
    private var last_failed_sync: Long = 0
    private var last_failed_sync_msg: String? = null
    private val last_status_data: String? = null
    private var allow_search = false
    private var gate_id: Long = 0
    private var questionnaire_support: Boolean? = false
    fun setAllow_search(allow_search: Boolean) {
        this.allow_search = allow_search
    }

    override fun isDebug(): Boolean {
        return false
    }

    override fun isConfigured(): Boolean {
        return true
    }

    override fun getApiVersion(): Int {
        return PretixApi.SUPPORTED_API_VERSION
    }

    override fun getApiUrl(): String {
        return "http://example.org"
    }

    override fun getDeviceKnownVersion(): Int {
        return 0
    }

    override fun setDeviceKnownVersion(value: Int) {}
    override fun getDeviceKnownInfo(): JSONObject {
        return JSONObject()
    }

    override fun setDeviceKnownInfo(value: JSONObject) {}
    override fun getDeviceKnownName(): String {
        return last_failed_sync_msg!!
    }

    override fun setDeviceKnownName(`val`: String) {
        last_failed_sync_msg = `val`
    }

    override fun getDeviceKnownGateName(): String? {
        return null
    }

    override fun setDeviceKnownGateName(value: String) {}

    override fun getDeviceKnownGateID(): Long {
        return gate_id
    }

    override fun setDeviceKnownGateID(value: Long?) {
        gate_id = value ?: 0
    }

    override fun getApiKey(): String {
        return "12345"
    }

    override fun getOrganizerSlug(): String {
        return organizer_slug
    }

    val eventSlug: String
        get() = event_slug
    val subEventId: Long?
        get() = null

    override fun getLastDownload(): Long {
        return last_download
    }

    override fun setLastDownload(`val`: Long) {
        last_download = `val`
    }

    override fun getLastSync(): Long {
        return last_sync
    }

    override fun setLastSync(`val`: Long) {
        last_sync = `val`
    }

    override fun getLastCleanup(): Long {
        return last_cleanup
    }

    override fun setLastCleanup(`val`: Long) {
        last_cleanup = `val`
    }

    override fun getLastFailedSync(): Long {
        return last_failed_sync
    }

    override fun setLastFailedSync(`val`: Long) {
        last_failed_sync = `val`
    }

    override fun getLastFailedSyncMsg(): String {
        return last_failed_sync_msg!!
    }

    override fun setLastFailedSyncMsg(`val`: String) {
        last_failed_sync_msg = `val`
    }

    override fun getPosId(): Long? {
        return null
    }

    override fun setKnownPretixVersion(`val`: Long) {}
    override fun getKnownPretixVersion(): Long {
        return 0L
    }

    override fun setQuestionnaireSupportEnabled(`val`: Boolean?) {
        questionnaire_support = `val`
    }

    override fun getQuestionnaireSupportEnabled(): Boolean? {
        return questionnaire_support
    }

    override fun getAutoSwitchRequested(): Boolean {
        return false
    }

    override fun getSyncCycleId(): String {
        return "1"
    }

    override fun getSynchronizedEvents(): List<String> {
        return listOf(event_slug)
    }

    override fun getSelectedSubeventForEvent(event: String): Long? {
        return null
    }

    override fun getSelectedCheckinListForEvent(event: String): Long {
        return 1L
    }

    override fun getKnownLiveEventSlugs(): Set<String> {
        return emptySet<String>()
    }

    override fun setKnownLiveEventSlugs(slugs: Set<String>?) {
    }
}