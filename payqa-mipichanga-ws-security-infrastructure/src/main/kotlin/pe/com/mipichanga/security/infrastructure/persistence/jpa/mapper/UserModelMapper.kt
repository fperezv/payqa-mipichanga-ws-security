package pe.com.mipichanga.security.infrastructure.persistence.jpa.mapper

import dev.payqa.scaffolding.apicrud.design.models.mapper.ModelMapper
import pe.com.mipichanga.security.domain.common.enums.SocialNetwork
import pe.com.mipichanga.security.domain.models.UserModel
import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.UserEntity

object UserModelMapper : ModelMapper<UserModel, UserEntity>() {

    override fun map(input: UserModel): UserEntity =
        with(input) {
            UserEntity(
                id = id,
                password = password,
                name = name,
                email = email,
                mobilePhone = mobilePhone,
                documentType = documentType,
                documentNumber = documentNumber,
                firebaseToken = firebaseToken,
                socialId = socialId,
                socialName = socialName
            )
        }

    override fun inverseMap(input: UserEntity): UserModel =
        with(input) {
            UserModel(
                id = id,
                name = name,
                email = email,
                mobilePhone = mobilePhone,
                documentType = documentType,
                documentNumber = documentNumber,
                firebaseToken = firebaseToken,
                socialId = socialId,
                socialName = SocialNetwork.values().firstOrNull { it.code == socialName }?.name
            )
        }

}