package com.mesh2osmand.android.app.meshtastic

import org.meshtastic.core.api.contract.model.SubscriptionEvents
import org.meshtastic.core.api.contract.model.events.NodeDBRecordUpdatedEvent
import org.meshtastic.core.api.contract.model.events.PositionPacketReceivedEvent
import org.meshtastic.core.api.contract.model.events.TextMessagePacketReceivedEvent
import org.meshtastic.core.service.IMeshEventListener

class MeshEventListener(private val meshtasticListener: IMeshtasticListener?): IMeshEventListener.Stub() {


    override fun onEvent(eventType: String?, eventPayloadJson: String?) {

        if(eventType == SubscriptionEvents.RADIO_DEVICE_CONNECTED){
            meshtasticListener?.onRadioDeviceConnected()
        }
        else if (eventType == SubscriptionEvents.RADIO_DEVICE_DISCONNECTED){
            meshtasticListener?.onRadioDeviceDisconnected()
        }
        else if (eventType == SubscriptionEvents.NODE_DB_RECORD_UPDATED){

            val event = NodeDBRecordUpdatedEvent.parseFromJson(eventPayloadJson)

            if(event != null) {
                meshtasticListener?.onNodeDBRecordUpdated(event)
            }
        }
        else if (eventType == SubscriptionEvents.TEXT_MESSAGE_PACKET_RECEIVED){

            val event = TextMessagePacketReceivedEvent.parseFromJson(eventPayloadJson)

            if(event != null) {
                meshtasticListener?.onTextMessagePacketReceived(event)
            }
        }
        else if (eventType == SubscriptionEvents.POSITION_PACKET_RECEIVED){

            val event = PositionPacketReceivedEvent.parseFromJson(eventPayloadJson)

            if(event != null) {
                meshtasticListener?.onPositionPacketReceived(event)
            }
        }
    }
}