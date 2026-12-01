.class public final Lc/d/b/a/e/d/ua;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/d/va;


# static fields
.field public static final a:Lc/d/b/a/e/d/l2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/d/l2<",
            "Ljava/lang/Long;",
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

    const-string v1, "measurement.id.max_bundles_per_iteration"

    const-wide/16 v2, 0x0

    invoke-virtual {v0, v1, v2, v3}, Lc/d/b/a/e/d/q2;->a(Ljava/lang/String;J)Lc/d/b/a/e/d/l2;

    const-string v1, "measurement.max_bundles_per_iteration"

    const-wide/16 v2, 0x2

    invoke-virtual {v0, v1, v2, v3}, Lc/d/b/a/e/d/q2;->a(Ljava/lang/String;J)Lc/d/b/a/e/d/l2;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/d/ua;->a:Lc/d/b/a/e/d/l2;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final zza()J
    .locals 2

    sget-object v0, Lc/d/b/a/e/d/ua;->a:Lc/d/b/a/e/d/l2;

    invoke-virtual {v0}, Lc/d/b/a/e/d/l2;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    return-wide v0
.end method
