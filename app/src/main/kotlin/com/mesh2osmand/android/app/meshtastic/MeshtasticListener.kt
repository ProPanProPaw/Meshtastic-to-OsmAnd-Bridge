package com.mesh2osmand.android.app.meshtastic

import com.mesh2osmand.android.app.IAidlService
import org.meshtastic.core.api.contract.model.events.NodeDBRecordUpdatedEvent
import org.meshtastic.core.api.contract.model.events.PositionPacketReceivedEvent
import org.meshtastic.core.api.contract.model.events.TextMessagePacketReceivedEvent

interface IMeshtasticListener : IAidlService {

    fun onNodeDBRecordUpdated(event: NodeDBRecordUpdatedEvent)
    fun onTextMessagePacketReceived(event: TextMessagePacketReceivedEvent)


    fun onRadioDeviceConnected()
    fun onRadioDeviceDisconnected()

    fun onPositionPacketReceived(event: PositionPacketReceivedEvent)
}

