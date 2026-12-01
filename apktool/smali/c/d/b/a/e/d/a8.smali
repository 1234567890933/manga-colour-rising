.class public final Lc/d/b/a/e/d/a8;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/d/b8;


# static fields
.field public static final a:Lc/d/b/a/e/d/l2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/d/l2<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:Lc/d/b/a/e/d/l2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/d/l2<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:Lc/d/b/a/e/d/l2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/d/l2<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lc/d/b/a/e/d/q2;

    const-string v1, "com.google.android.gms.measurement"

    invoke-static {v1}, Lc/d/b/a/e/d/i2;->a(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/d/b/a/e/d/q2;-><init>(Landroid/net/Uri;)V

    const-string v1, "measurement.client.ad_impression"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/d/q2;->c(Ljava/lang/String;Z)Lc/d/b/a/e/d/l2;

    move-result-object v1

    sput-object v1, Lc/d/b/a/e/d/a8;->a:Lc/d/b/a/e/d/l2;

    const-string v1, "measurement.service.separate_public_internal_event_blacklisting"

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/d/q2;->c(Ljava/lang/String;Z)Lc/d/b/a/e/d/l2;

    move-result-object v1

    sput-object v1, Lc/d/b/a/e/d/a8;->b:Lc/d/b/a/e/d/l2;

    const-string v1, "measurement.service.ad_impression"

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/d/q2;->c(Ljava/lang/String;Z)Lc/d/b/a/e/d/l2;

    move-result-object v1

    sput-object v1, Lc/d/b/a/e/d/a8;->c:Lc/d/b/a/e/d/l2;

    const-string v1, "measurement.id.service.ad_impression"

    const-wide/16 v2, 0x0

    invoke-virtual {v0, v1, v2, v3}, Lc/d/b/a/e/d/q2;->a(Ljava/lang/String;J)Lc/d/b/a/e/d/l2;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    sget-object v0, Lc/d/b/a/e/d/a8;->a:Lc/d/b/a/e/d/l2;

    invoke-virtual {v0}, Lc/d/b/a/e/d/l2;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final b()Z
    .locals 1

    sget-object v0, Lc/d/b/a/e/d/a8;->b:Lc/d/b/a/e/d/l2;

    invoke-virtual {v0}, Lc/d/b/a/e/d/l2;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final e()Z
    .locals 1

    sget-object v0, Lc/d/b/a/e/d/a8;->c:Lc/d/b/a/e/d/l2;

    invoke-virtual {v0}, Lc/d/b/a/e/d/l2;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final zza()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
