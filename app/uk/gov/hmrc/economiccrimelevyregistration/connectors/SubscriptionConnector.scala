/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.economiccrimelevyregistration.connectors

import uk.gov.hmrc.economiccrimelevyregistration.models.integrationframework.{
  CreateEclSubscriptionResponse,
  GetSubscriptionResponse,
  Subscription,
  SubscriptionStatusResponse
}
import uk.gov.hmrc.http.HeaderCarrier

import scala.concurrent.Future

trait SubscriptionConnector {

  // TODO cross-regime API#1534 to be implemented in tranche 7
  def getSubscriptionStatus(
    idType: String,
    idValue: String
  )(implicit hc: HeaderCarrier): Future[SubscriptionStatusResponse]

  def subscribeToEcl(businessPartnerId: String, subscription: Subscription)(implicit
    hc: HeaderCarrier
  ): Future[CreateEclSubscriptionResponse]

  def getSubscription(
    eclReference: String
  )(implicit hc: HeaderCarrier): Future[GetSubscriptionResponse]

}
