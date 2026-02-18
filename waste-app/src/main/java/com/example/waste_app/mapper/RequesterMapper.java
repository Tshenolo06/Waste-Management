package com.example.waste_app.mapper;

import com.example.waste_app.dto.RequesterDto;
import com.example.waste_app.entities.Requester;

public class RequesterMapper {

	public static Requester mapToRequester(RequesterDto requesterDto) {

		Requester requester = new Requester(

				requesterDto.getId(), requesterDto.getRequestername(), requesterDto.getEmail(),

				requesterDto.getStatus(), requesterDto.getRequestedTime(), requesterDto.getDriver()

		);

		return requester;
	}

	public static RequesterDto mapToRequesterDto(Requester requester) {

		RequesterDto requesterDto = new RequesterDto(

				requester.getId(), requester.getRequestername(), requester.getEmail(),

				requester.getStatus(), requester.getRequestedTime(), requester.getDriver()

		);

		return requesterDto;

	}

}
