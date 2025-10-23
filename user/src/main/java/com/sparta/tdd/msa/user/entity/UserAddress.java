package com.sparta.tdd.msa.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Comment;

@Embeddable
@Getter
@Table(name = "p_user_address")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserAddress {

    @Comment("기본주소")
    @Column(name = "address", nullable = false)
    private String jibunAddress;
    @Comment("도로명주소")
    @Column(name = "road_address", nullable = false)
    private String roadAddress;
    @Comment("상세주소")
    @Column(name = "detail_address", nullable = false)
    private String detailAddress;
    @Comment("위도")
    @Column(name = "latitude", nullable = false)
    private Double latitude;
    @Comment("경도")
    @Column(name = "longitude", nullable = false)
    private Double longitude;
    @Comment("주소별칭")
    @Column(name = "alias")
    private String alias;
    @Column(name = "is_primary")
    private Boolean isPrimary;

    @Builder
    public UserAddress(String jibunAddress, String roadAddress,
        String detailAddress, Double latitude, Double longitude,
        String alias, Boolean isPrimary) {
        this.jibunAddress = jibunAddress;
        this.roadAddress = roadAddress;
        this.detailAddress = detailAddress;
        this.latitude = latitude;
        this.longitude = longitude;
        this.alias = alias;
        this.isPrimary = isPrimary != null ? isPrimary : false;
    }
}