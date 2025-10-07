<template>
    <div>
    <!-- 페이지 헤더 -->
    <div>
      <ol class="breadcrumb pull-right"></ol>
      <h1 class="page-header"></h1>
    </div>

    <!-- 차량 등록 제목 -->
    <main class="mobile-content">
      <div class="grid-wrapper">
        <div class="search-list">
          <div class="list-top">
            <div class="list-title ic-title-mark">등록한 차량</div>
          </div>
        </div>
      </div>

      <!-- 배너 -->
      <div id="rsCarBannerDiv" class="s_banner_wrap">
        <div id="rsCarBanner" class="s_banner visible pd5 car-s-banner">
          <div class="banner_inner">
            <p><em><img src="@/assets/new_img.png" alt="신규등록 이미지" id="rsCarNew" /></em></p>
            <strong></strong>
          </div>
        </div>
      </div>

      <!-- 페이지 정보 및 버튼 -->
      <div class="controller">
        <span id="rsCarPagingInfo" class="pagingInfo"> </span>
      </div>
      <hr class="h_bg_type" />

      <!-- 기본정보 섹션 -->
      <section class="grid-wrapper sh-car">
        <div class="search-list">
          <div class="list-top title_btn">
            <div class="list-title ic-title-mark">기본정보</div>
            <a id="rsCarApplyBtn">사용승인</a>
            <a id="rsCarCommuBtn">답변하기</a>
          </div>
        </div>

        <!-- 폼 영역 -->
        <div class="search-condition con-box">
          <!-- 반복되는 row_auto 구조는 반복 컴포넌트로 분리 가능 -->
          <div class="row_auto" v-for="(item, index) in carFormFields" :key="index">
            <div class="condition-title col">
              {{ item.label }}<em v-if="item.required" class="check car-check"></em>
            </div>
            <div class="input-wrapper flex-1">
              <template v-if="item.type === 'input'">
                <input :type="item.inputType || 'text'" :id="item.id" v-model="form[item.model]" />
              </template>
              <template v-else-if="item.type === 'select'">
                <div class="select-group">
                  <select :id="item.id" v-model="form[item.model]">
                    <option v-for="opt in item.options" :value="opt.value" :key="opt.value">
                      {{ opt.label }}
                    </option>
                  </select>
                </div>
              </template>
              <template v-else-if="item.type === 'buttonInput'">
                <button class="in_btn-white" :id="item.buttonId">찾기</button>
                <input type="text" :id="item.id" v-model="form[item.model]" disabled />
              </template>
            </div>
          </div>
        </div>
      </section>

      <!-- 부가정보 섹션 (복사 구조) -->
      <!-- 공유정보 섹션 (복사 구조) -->

      <!-- 버튼 영역 -->
      <div class="row_auto">
        <div class="input-wrapper flex-1 m-t-40">
          <button class="btn-cancel" id="rsCarCancelBtn">취소</button>
          <button class="btn-save" id="rsCarSaveBtn">저장</button>
          <button class="btn-save" id="rsCarDelBtn">삭제</button>
          <button class="btn-save" id="rsCarShEndBtn">공유종료</button>
        </div>
      </div>
    </main>
  </div>
</template>

<script setup>
import WMSUtil from '@/utils/wms.js'
import { onMounted } from 'vue'

var RsCarListApp = function() {
    "use strict";
    /************************************************
     *전역 객체 선언부 (return 상위부분에 선언해야함)
     ************************************************/
	var modFlag;
	var carJson;
	var localStorageData = JSON.parse(localStorage.getItem('storageData'));
	
	return {
        init: function () {
			//차량 SelectBox
			WMSUtil.fnCombo.selectBox('rsCarCarClsCd', 'VHCOPTY'); //차량구분
			WMSUtil.fnCombo.selectBox('rsCarCarModCd', 'VHCTYPE'); //차종구분
			WMSUtil.fnCombo.selectBox('rsCarCarOprCd', 'CAROPRCD'); //운송구분
			WMSUtil.fnCombo.selectBox('rsCarCarTempCd', 'SKUGR01'); //온도구분
			WMSUtil.fnCombo.selectBox('rsCarUseYn', 'USE_YN');
			WMSUtil.fnCombo.selectBox('rsCarShPrdCls', 'SHPRDCLS'); //공유범위
			
			//차량규격 SelectBox
			fnMakeCarType();
			
			//차량 이벤트
			fnEvent();
			
			fnSlick(0);
			
			fnClearViews();
			
			//차량목록조회
			//fnListCar();
			
			//매칭내역에서 넘어왔을때
			if(localStorageData){
				fnCarDetail(localStorageData.SH_ID);
				localStorage.setItem('storageData', null);
			}
        }
    };
    
    //차량규격 SelectBox
    function fnMakeCarType(){
		$.ajax({
            url : "/ctrl/rs/car/listCarType",
			type:"POST",
    		dataType:"json",
        data: { test: '1' },
    		cache:false,
    		success:function(result){
				console.log(result);
				var $carType = $('#rsCarCarType');
				result.dt_car_type.forEach((obj) => {
					$carType.append($('<option/>', {value:obj.VALUE, text:obj.TEXT}).data("carTypeObj", obj));
				});
				$carType.change(function(){
					var obj = $(this).find("option:selected").data("carTypeObj");
					if($(this).val()){
						$("#rsCarCarLodCbm").val(obj.CBM);
						$("#rsCarCarLodWgt").val(obj.WEIGHT);
						$("#rsCarCarLodWdt").val(obj.WIDTH);
						$("#rsCarCarLodLen").val(obj.LENGTH);
						$("#rsCarCarLodHgt").val(obj.HEIGHT);
					}else{
						$("#rsCarCarLodCbm").val();
						$("#rsCarCarLodWgt").val();
						$("#rsCarCarLodWdt").val();
						$("#rsCarCarLodLen").val();
						$("#rsCarCarLodHgt").val();
					}
				});
			},
  error: function (xhr, status, error) {
    console.error('❌ 에러', xhr, status, error)
  }
		});
	}
    
    function fnEvent(){
		$('#rsCarCmPrice').on('input', function() {
            // 숫자가 아닌 모든 문자 제거
            let input = this.value.replace(/[^0-9]/g, '');

            // 세 자리마다 , 추가
            input = input.replace(/\B(?=(\d{3})+(?!\d))/g, ',');

            // 변환된 값을 다시 input에 반영
            this.value = input;
        });
		
		//차량 사진 클릭
		$('#rsCarImgBtn').change(function(event){
			var fileForm = /(.*?)\.(jpg|jpeg|png|gif|bmp|pdf)$/i;
			if(!$(this).val().match(fileForm)) {
		    	alert("이미지 파일만 업로드 가능합니다.");
		        return;
		    }
		    
			if($('.car-filebox').length > 2){
				alert("이미지는 최대 3개 등록가능합니다.");
				return;
			}
			
			var fileList = $('#rsCarImgBtn').data('file-list');
			if(!fileList){
				fileList = [];
			}
			
			var file = event.target.files[0];
			fileList.push(file);
			$('#rsCarImgBtn').data('file-list', fileList);
			
		    var reader = new FileReader();
		    reader.onload = function(e) {
				var $fileBoxDiv = $('<div/>', {class: 'file_img car-filebox'});
				var $img = $('<img/>', {src: e.target.result});
				var $fileDel = $('<a/>', {class: 'file_del'});
				
				$fileDel.click(function(){
					$fileBoxDiv.remove();
				});
				$fileBoxDiv.append($img);
				$fileBoxDiv.append($fileDel);
				$('.car-filebox-p').before($fileBoxDiv);
		    }
		    reader.readAsDataURL(file);
		});
		
		
		//차량 등록증 클릭
		$('#rsCarCardImgBtn').change(function(event){
			var fileForm = /(.*?)\.(jpg|jpeg|png|gif|bmp|pdf)$/i;
			if(!$(this).val().match(fileForm)) {
		    	alert("이미지 파일만 업로드 가능합니다.");
		        return;
		    }
		    
			if($('.car-card-filebox').length > 2){
				alert("이미지는 최대 3개 등록가능합니다.");
				return;
			}
			
			var fileList = $('#rsCarCardImgBtn').data('file-list');
			if(!fileList){
				fileList = [];
			}
			
			var file = event.target.files[0];
			fileList.push(file);
			$('#rsCarCardImgBtn').data('file-list', fileList);
			
		    var reader = new FileReader();
		    reader.onload = function(e) {
				var $fileBoxDiv = $('<div/>', {class: 'file_img car-card-filebox'});
				var $img = $('<img/>', {src: e.target.result});
				var $fileDel = $('<a/>', {class: 'file_del'});
				
				$fileDel.click(function(){
					$fileBoxDiv.remove();
				});
				$fileBoxDiv.append($img);
				$fileBoxDiv.append($fileDel);
				$('.car-card-filebox-p').before($fileBoxDiv);
		    }
		    reader.readAsDataURL(file);
		});
		
		//사업자등록번호
		$('#rsCarBrNo').on('input', function() {
		    let input = $(this).val().replace(/\D/g, ''); // 숫자가 아닌 문자는 모두 제거
		    
		    // 입력값의 길이를 10자리로 제한
		    if (input.length > 10) {
		        input = input.substring(0, 10);
		    }
		    
		    let formattedNumber = '';
		
		    if (input.length > 0) {
		        // 3자리-2자리-5자리 형식으로 분리
		        let part1 = input.substring(0, 3); // 처음 3자리
		        let part2 = input.substring(3, 5); // 그 다음 2자리
		        let part3 = input.substring(5);    // 그 이후 나머지
		
		        formattedNumber = part1;
		        if (part2) {
		            formattedNumber += '-' + part2;
		        }
		        if (part3) {
		            formattedNumber += '-' + part3;
		        }
		    }
		
		    $(this).val(formattedNumber);
		});
		
		//전화번호
		$('#rsCarTelNo').on('input', function() {
			this.value = this.value.replace(/[^0-9]/g, '');
			
			if (this.value.length > 11) {
		        this.value = this.value.slice(0, 11);
		    }
			
            let formattedNumber = '';

            // 숫자 개수에 따른 포맷 적용
            if (this.value.length === 9) {
                formattedNumber = this.value.slice(0, 2) + '-' + this.value.slice(2, 5) + '-' + this.value.slice(5);
            } else if (this.value.length === 10) {
                formattedNumber = this.value.slice(0, 2) + '-' + this.value.slice(2, 6) + '-' + this.value.slice(6);
            } else if (this.value.length === 11) {
                formattedNumber = this.value.slice(0, 3) + '-' + this.value.slice(3, 7) + '-' + this.value.slice(7);
            } else {
                formattedNumber = this.value; // 기본적으로 숫자만 반환
            }
            this.value = formattedNumber;
		});

		//신규등록클릭
		$('#rsCarNew').click(function(){
			fnClearViews();
		});
		
		//사용승인버튼클릭
		$('#rsCarApplyBtn').click(function(){
			if(!carJson.CAR_ID){
				alert('선택된 차량이 없습니다.');
				return;
			}else if(carJson.SH_USE_YN !== "A"){
				alert("공유신청된 차량만 승인할 수 있습니다.");
				return;
			}
			
			if(confirm("사용승인 하시겠습니까?")){
				fnCarApply();
			}
		});
		
		//소통답변클릭
		$('#rsCarCommuBtn').click(function(){
			if(!carJson.CAR_ID){
				alert('선택된 차량이 없습니다.');
				return;
			}else if(!carJson.COM_NO){
				alert('문의내역이 없습니다.');
				return;
			}
			//App.prcsStart();
			var param = carJson;
			param.modFlag = modFlag;
	        PopApp.paragonOpenPopup({
				ajaxUrl: '/ctrl/rs/share/board/popup',
	   			id:'modalShareBoardPop',
	   			width: '800',
	   			data:param,
	   			closeEvent:function(){
					fnCarDetail(carJson.CAR_ID);	   
			    }
	        });
		});
		
		//공유정보 기존정보로 리셋
		$('#rsCarCancelBtn').click(function(){
			if(carJson.CAR_ID){
				fnCarDetail(carJson.CAR_ID);
			}
		});
		
		//차량 저장
		$('#rsCarSaveBtn').click(function(){
			if(carJson.CAR_ID && (carJson.SH_USE_YN === "A" || carJson.SH_USE_YN === "S")){
				alert("해당 차량은 공유 "+carJson.SH_USE_YN_NM+"중 으로 수정 할 수 없습니다.");
				return;
			}
			if(fnCheckValidate()){
				if(confirm("저장하시겠습니까?")){
					fnSaveCar();
				}
			}
		});
		
		//차량 삭제
		$('#rsCarDelBtn').click(function(){
			if(carJson.CAR_ID){
				if(carJson.SH_USE_YN === "R" || carJson.SH_USE_YN === "A" || carJson.SH_USE_YN === "S"){
					alert("해당 차량은 공유 "+carJson.SH_USE_YN_NM+"중 으로 삭제 할 수 없습니다.");
					return;
				}
				
				if(confirm("삭제하시겠습니까?")){
					fnDelCar();
				}
			}
		});
		
		//차량 삭제
		$('#rsCarShEndBtn').click(function(){			
			if(carJson.CAR_ID && carJson.SH_USE_YN !== "S"){
				alert("자원이 사용중일 떄만 공유종료 할 수 있습니다.");
				return;
			}
			
			if(confirm("공유 종료 하시겠습니까?")){
				fnEndCar();
			}
		});
		
		//주소찾기
		$('#rsCarDtAddrBtn').click(function(){			
	        new daum.Postcode({
	            oncomplete: function(data) {
	                // 팝업에서 검색결과 항목을 클릭했을때 실행할 코드를 작성하는 부분.
	
	                // 각 주소의 노출 규칙에 따라 주소를 조합한다.
	                // 내려오는 변수가 값이 없는 경우엔 공백('')값을 가지므로, 이를 참고하여 분기 한다.
	                var addr = ''; // 주소 변수
	
	                //사용자가 선택한 주소 타입에 따라 해당 주소 값을 가져온다.
	                if (data.userSelectedType === 'R') { // 사용자가 도로명 주소를 선택했을 경우
	                    addr = data.roadAddress;
	                } else { // 사용자가 지번 주소를 선택했을 경우(J)
	                    addr = data.jibunAddress;
	                }
	                $('#rsCarDtAddr').data("areaNm1", data.sido);
					$('#rsCarDtAddr').data("areaNm2", data.sigungu);

					var geocoder = new kakao.maps.services.Geocoder();

					var callback = function(result, status) {
						if (status === kakao.maps.services.Status.OK) {
							$('#rsCarDtAddr').data("longiNo", result[0].x);
							$('#rsCarDtAddr').data("latiNo", result[0].y);
						}
					};
					geocoder.addressSearch(data.roadAddress, callback);
										
	                // 우편번호와 주소 정보를 해당 필드에 넣는다.
	                $('#rsCarDtAddr').val(addr);
	                // 커서를 상세주소 필드로 이동한다.
	                $('#rsCarDtaddr2').focus();
	            }
	        }).open();
		});
	}
	
	function fnSlick(count){
		var $status = $('#rsCarPagingInfo');
		var $slickElement = $('#rsCarBanner');
		$slickElement.on('init reInit afterChange', function (event, slick, currentSlide, nextSlide) {
		  var i = (currentSlide ? currentSlide : 0) + 1;
		  $status.text(i + ' / ' + (parseInt(count)+1));
		});
		
		$slickElement.slick({
			accessibility: false,
			speed: 500,				
			autoplay:false,
			infinite:true,			//무한반복(true or false) 접근성심사시 false 로 변경
			slidesToShow: 3,		//한번에 보여줄 슬라이드 아이템 개수
			slidesToScroll: 1,		 //한번에 넘길 슬라이드 아이템 개수
			autoplaySpeed: 5000,
	   });
	}
	
	function fnListCar(){
//		fnClearViews();
		//App.prcsStart();
		$.ajax({
			url:'/ctrl/rs/car/listCar',
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				$('#rsCarBanner').slick('unslick');
				$('.car-inner').remove();
				
				result.dt_car.forEach((item) => {
					var filePath = '/img/share/no_img.png';
					var $bannerInnerDiv = $('<div/>', {class:'banner_inner car-inner'}).data('car-json', item);
					var $p = $('<p/>');
					var $em = $('<em/>');
					if(item.SH_USE_YN === "A"){
						$em.addClass("req_img");
					}else if(item.COM_NO){
						$em.addClass("qna_img");
					}
					var $img = $('<img/>').attr('src', !item.FILE_PATH?filePath:item.FILE_PATH);
					var $strong = $('<strong/>', {text: item.CAR_FULL_NO});
					$em.append($img);
					$p.append($em);
					$bannerInnerDiv.append($p);
					$bannerInnerDiv.append($strong);
					
					$bannerInnerDiv.click(function(){
						$('.car-inner').removeClass('car-inner-selected');
						$bannerInnerDiv.addClass('car-inner-selected');						
						fnCarDetail($(this).data('car-json').CAR_ID);
					});
					
					$('.car-s-banner').append($bannerInnerDiv);			
				});
				
				//App.prcsEnd();
				
				fnSlick(result.dt_car.length);
    		}
		});
	}
	
	function fnCarDetail(carId){
		fnClearViews();
		//App.prcsStart();
		var param = {
			carId : carId
		}
		$.ajax({
            url : "/ctrl/rs/car/carDetail",
            data : param,
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				modFlag = "U";
				carJson = result;
				
				$("#rsCarShUseYn").prop("disabled", false);
				var shUseYn = result.SH_USE_YN;
				if(shUseYn === "E"){
					$("#rsCarShUseYn option").remove();
					$("#rsCarShUseYn").append($('<option/>', {value:'E', text:'종료'}));
					$("#rsCarShUseYn").append($('<option/>', {value:'R', text:'등록'}));
					$("#rsCarShUseYn").val(shUseYn);
				}else if(shUseYn === "N" || shUseYn === "R"){
					$("#rsCarShUseYn option").remove();
					$("#rsCarShUseYn").append($('<option/>', {value:'N', text:'미등록'}));
					$("#rsCarShUseYn").append($('<option/>', {value:'R', text:'등록'}));
					$("#rsCarShUseYn").val(shUseYn);
				}else{
					$("#rsCarShUseYn option").remove();
					$("#rsCarShUseYn").append($('<option/>', {value:shUseYn, text:result.SH_USE_YN_NM}));
					$("#rsCarShUseYn").prop("disabled", true);
				}
				//기본정보
				$('#rsCarCarNo').val(result.CAR_NO);
				$('#rsCarCarFullNo').val(result.CAR_FULL_NO);
				$('#rsCarBrNo').val(result.BR_NO);
				$('#rsCarTelNo').val(result.TEL_NO);
				$('#rsCarCarCpNm').val(result.CAR_CP_NM);
				$('#rsCarCarLodCbm').val(result.CAR_LOD_CBM);
				$('#rsCarCarLodWgt').val(result.CAR_LOD_WGT);
				$('#rsCarCarLodWdt').val(result.CAR_LOD_WDT);
				$('#rsCarCarLodLen').val(result.CAR_LOD_LEN);
				$('#rsCarCarLodHgt').val(result.CAR_LOD_HGT);
				$('#rsCarDtAddr').val(result.DT_ADDR);
				$('#rsCarCarDtAddr2').val(result.DT_ADDR2);
				$('#rsCarCmPrice').val(result.CM_PRICE);
				$('#rsCarCarClsCd').val(result.CAR_CLS_CD).prop("selected", true);
				$('#rsCarCarOprCd').val(result.CAR_OPR_CD).prop("selected", true);
				$('#rsCarCarTempCd').val(result.CAR_TEMP_CD).prop("selected", true);
				$('#rsCarCarModCd').val(result.CAR_MOD_CD).prop("selected", true);
				$('#rsCarCarType').val(result.CAR_TYPE).prop("selected", true);
				$('#rsCarUseYn').val(result.USE_YN).prop("selected", true);
                $('#rsCarDtAddr').data("longiNo", result.LONGI_NO);
				$('#rsCarDtAddr').data("latiNo", result.LATI_NO);
				$('#rsCarDtAddr').data("areaNm1", result.AREA_NM1);
				$('#rsCarDtAddr').data("areaNm2", result.AREA_NM2);
				//부가정보
				$('#rsCarCarReleDt').val(result.CAR_RELE_DT);
				$('#rsCarCarYear').val(result.CAR_YEAR);
				$('#rsCarPassYn').val(result.PASS_YN).prop("selected", true);
				$('#rsCarDiviYn').val(result.DIVI_YN).prop("selected", true);
				$('#rsCarGeraYn').val(result.GERA_YN).prop("selected", true);
				$('#rsCarAirYn').val(result.AIR_YN).prop("selected", true);
				$('#rsCarCarTempYn').val(result.CAR_TEMP_YN).prop("selected", true);
				$('#rsCarCarGpsYn').val(result.CAR_GPS_YN).prop("selected", true);
				//공유정보
				$('#rsCarShUseYn').val(result.SH_USE_YN).prop("selected", true);
				$('#rsCarShPrdCls').val(result.SH_PRD_CLS).prop("selected", true);
				$('#rsCarShPrd').val(result.SH_PRD);
				$('#rsCarShSqu').val(result.SH_SQU).prop("selected", true);
				$('#rsCarShLkCls').val(result.SH_SQU).prop("selected", true);
				$('#rsCarShDt').val(result.SH_DT);
				
				$('.car-filebox').remove();
				$('.car-card-filebox').remove();
				//App.prcsEnd();
				
				if(result.CAR_FILE_SEQ){
					var param = {};
					param.fileMSeq = result.CAR_FILE_SEQ;
					param.class = "car-filebox";
					fnGetFileList(param);
				}
				
				if(result.CAR_CARD_FILE_SEQ){
					var param = {};
					param.fileMSeq = result.CAR_CARD_FILE_SEQ;
					param.class = "car-card-filebox";
					fnGetFileList(param);
				}
    		}
		});
	}
	
	function fnGetFileList(param){
		$.ajax({
            url : "/ctrl/rs/car/listCarFiles",
            data : param,
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){				
				result.dt_files.forEach(function(item){
					var $fileBoxDiv = $('<div/>', {class: 'file_img '+param.class}).data('car-filebox', item);
					var $img = $('<img/>', {src: item.FILE_PATH});
					var $fileDel = $('<a/>', {class: 'file_del'});
					
					$fileDel.click(function(){
						if(confirm("삭제하시겠습니까?")){
							fnDelFile($fileBoxDiv);
						}
					});
					
					$fileBoxDiv.append($img);
					$fileBoxDiv.append($fileDel);
					$('.'+param.class+'-p').before($fileBoxDiv);					
				});
			}
		});
	}
	
	function fnDelFile(fileDiv){
		//App.prcsStart();
		var fileJson = fileDiv.data('car-filebox');
		$.ajax({
            url : "/ctrl/rs/car/deleteCarFile",
            data : {fileDSeq:fileJson.FILE_D_SEQ},
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				fileDiv.remove();
				var $carInnerSelectedImg = $('.car-inner-selected').find('img');
				if($('.car-filebox').length === 0){
					$carInnerSelectedImg.attr('src', '/img/share/no_img.png');
				}else if(carInnerSelectedImg[0].src.includes(fileJson.FILE_PATH) !== -1){
					var imgSrc = $('.car-filebox').find('img')[0].src;
					$carInnerSelectedImg.attr('src', imgSrc.replace(window.location.origin, ''));
				}
				
				alert(result.msgTxt);
				//App.prcsEnd();
			}
		});
	}

	function fnCheckValidate(){
		var isValid = true;
		$('.car-check').parent().next().find('input').each(function(_, item){
			if(!item.value){
				alert($(item).parent().prev().text().trim()+" 은(는) 필수 값 입니다.");
				$(item).focus();
				isValid = false;
				return false;
			}
		});
		
		if(!isValid){
			return false;
		}
		
		// 문자열을 Date 객체로 변환
		var shDt = new Date($('#rsCarShDt').val());
		var currentDate = WMSUtil.LocalDate(); // 현재 날짜
		
		// 날짜 비교
		if (shDt < currentDate) {
		    alert("공유시작일은 현재날짜보다 이전일로 할 수 없습니다.");
		    return false;
		}
		
		return true;
	}
	
	//공유정보 기존데이터로 변경
//	function fnShCarCancel(){
//        $('#rsCarShUseYn').val(carJson.SH_USE_YN).prop("selected", true);
//        $('#rsCarShPrdCls').val(carJson.SH_PRD_CLS).prop("selected", true);
//        $('#rsCarShPrd').val(carJson.SH_PRD);
//        $('#rsCarShSqu').val(carJson.SH_SQU).prop("selected", true);
//        $('#rsCarShLkCls').val(carJson.SH_LK_CLS).prop("selected", true);
//        $('#rsCarShDt').val(carJson.SH_DT);
//	}
	
	//차량 정보 저장
	function fnSaveCar(){
		//App.prcsStart();
		var formData = new FormData();
		var fileList = $('#rsCarImgBtn').data('file-list');
		if(fileList && fileList.length > 0){			
			for (var i = 0; i < fileList.length; i++) {
	    		var addfile = fileList[i];
				formData.append("files",addfile);
			}
		}
		
		//input text
		$('.sh-car .row_auto').find('input').each(function(_, item){			
			var jsonVal = item.id.replace('rsCar', '');
			jsonVal = jsonVal.charAt(0).toLowerCase()+jsonVal.slice(1, jsonVal.length);
//			formData.append('webPath', true);
			formData.append(jsonVal, item.value);
		});
		
		//selectbox
		$('.sh-car .row_auto').find('select').each(function(_, item){
			var jsonVal = item.id.replace('rsCar', '');
			jsonVal = jsonVal.charAt(0).toLowerCase()+jsonVal.slice(1, jsonVal.length);
			formData.append(jsonVal, $(item).val());
		});
		
		if($('#rsCarDtAddr').data("areaNm1")){
			formData.append("areaNm1", $('#rsCarDtAddr').data("areaNm1"));
			formData.append("areaNm2", $('#rsCarDtAddr').data("areaNm2"));
		}
		if($('#rsCarDtAddr').data("longiNo")){
			formData.append("longiNo", $('#rsCarDtAddr').data("longiNo"));
			formData.append("latiNo", $('#rsCarDtAddr').data("latiNo"));
		}
		
		formData.append("modFlag", modFlag);
		if(modFlag !== "I"){			
			formData.append("carId", carJson.CAR_ID);
			formData.append("shNo", carJson.SH_NO);
			formData.append("carFileSeq", carJson.CAR_FILE_SEQ);
			formData.append("carCardFileSeq", carJson.CAR_CARD_FILE_SEQ);
		}
		
		var selectedShUseYn = $('#rsCarShUseYn').val();
		var shFlag = "I";
		if(modFlag === "U"){
			shFlag = "U";
			if(carJson.SH_USE_YN === "E" && selectedShUseYn === "R"){
				shFlag = "I";
			}
		}
		formData.append("shFlag", shFlag);
		
        $.ajax({
            url : "/ctrl/rs/car/saveCar",
			data:formData,
    		type:"POST",
    		dataType:"json",
    		cache:false,
    		contentType: false,
    		processData: false,
    		success:function(result){
				var fileList = $('#rsCarCardImgBtn').data('file-list');
				if(fileList && fileList.length > 0){
					fnSaveCarCardFile(result, fileList);
				}else{
					alert(result.msgTxt);
					fnListCar();
				}
				
				fnCarDetail(result.CAR_ID);
    		}
		});
	}
	
	//창고 사용 승인.
	function fnCarApply(){
		var param = {
			shNo : carJson.SH_NO,
			shDt : carJson.SH_DT,
			shNm : carJson.SH_NM,
			conId : carJson.CON_ID,
			matNo : carJson.MAT_NO
		}
		$.ajax({
            url : "/ctrl/rs/car/saveApplyCar",
			data:param,
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				alert(result.msgTxt);
				fnListCar();
    		}
		});
	}
	
	function fnSaveCarCardFile(json, fileList){
		var formData = new FormData();
		for (var i = 0; i < fileList.length; i++) {
    		var addfile = fileList[i];
			formData.append("files",addfile);
		}
		
		formData.append("modFlag", modFlag);
		formData.append("carId", json.CAR_ID);
		if(modFlag !== "I"){			
			formData.append("fileMSeq", carJson.CAR_CARD_FILE_SEQ);
		}
		
		$.ajax({
            url : "/ctrl/rs/car/saveCarCardFile",
			data:formData,
    		type:"POST",
    		dataType:"json",
    		cache:false,
    		contentType: false,
    		processData: false,
    		success:function(result){
				alert(result.msgTxt);
				fnListCar();
    		}
		});
	}
	
	//차량 정보 삭제
	function fnDelCar(){
        $.ajax({
            url : "/ctrl/rs/car/deleteCar",
			data:{carId:carJson.CAR_ID},
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				alert(result.msgTxt);
				fnListCar();
				fnClearViews();
    		}
		});
	}
	
	//공유 종료
	function fnEndCar(){
		var param = {
			carId : carJson.CAR_ID,
			shNo : carJson.SH_NO
		}
        $.ajax({
            url : "/ctrl/rs/car/endCar",
			data:param,
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				alert(result.msgTxt);
				fnListCar();
    		}
		});
	}
    
    //input, checkbox, textarea 초기화
    function fnClearViews(){
		modFlag = "I";
		carJson = {};
		$('.sh-car .row_auto').find('input, textarea').val('');
		$('.sh-car .row_auto').find('option:first').prop("selected", true);
		$('.file_img').remove();
		$('#rsCarDtAddr').data("longiNo", '');
		$('#rsCarDtAddr').data("latiNo", '');
		$('#rsCarDtAddr').data("areaNm1", '');
		$('#rsCarDtAddr').data("areaNm2", '');
		$('#rsCarImgBtn').data('file-list', '');
		$('#rsCarCardImgBtn').data('file-list', '');
		$('#rsCarShDt').val(WMSUtil.LocalDate("",1));
		$("#rsCarShUseYn option").remove();
		$("#rsCarShUseYn").append($('<option/>', {value:'N', text:'미등록'}));
		$("#rsCarShUseYn").append($('<option/>', {value:'R', text:'등록'}));
	}
}();

onMounted(() => {
    RsCarListApp.init();
})
</script>

<style scoped>
</style>
