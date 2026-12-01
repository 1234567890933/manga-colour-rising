.class public final Lc/d/b/a/e/a/ep2;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/ep2;",
        "Lc/d/b/a/e/a/dp2;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzm:Lc/d/b/a/e/a/ep2;


# instance fields
.field private zzb:I

.field private zze:Ljava/lang/String;

.field private zzf:Lc/d/b/a/e/a/tq2;

.field private zzg:I

.field private zzh:Lc/d/b/a/e/a/vq2;

.field private zzi:I

.field private zzj:I

.field private zzk:I

.field private zzl:I


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/ep2;

    invoke-direct {v0}, Lc/d/b/a/e/a/ep2;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/ep2;->zzm:Lc/d/b/a/e/a/ep2;

    const-class v1, Lc/d/b/a/e/a/ep2;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lc/d/b/a/e/a/ep2;->zze:Ljava/lang/String;

    const/16 v0, 0x3e8

    iput v0, p0, Lc/d/b/a/e/a/ep2;->zzj:I

    iput v0, p0, Lc/d/b/a/e/a/ep2;->zzk:I

    iput v0, p0, Lc/d/b/a/e/a/ep2;->zzl:I

    return-void
.end method

.method public static v()Lc/d/b/a/e/a/ep2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/ep2;->zzm:Lc/d/b/a/e/a/ep2;

    return-object v0
.end method

.method public static synthetic w()Lc/d/b/a/e/a/ep2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/ep2;->zzm:Lc/d/b/a/e/a/ep2;

    return-object v0
.end method

.method public static synthetic x(Lc/d/b/a/e/a/ep2;Ljava/lang/String;)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/ep2;->zzb:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lc/d/b/a/e/a/ep2;->zzb:I

    iput-object p1, p0, Lc/d/b/a/e/a/ep2;->zze:Ljava/lang/String;

    return-void
.end method

.method public static synthetic y(Lc/d/b/a/e/a/ep2;Lc/d/b/a/e/a/vq2;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lc/d/b/a/e/a/ep2;->zzh:Lc/d/b/a/e/a/vq2;

    iget p1, p0, Lc/d/b/a/e/a/ep2;->zzb:I

    or-int/lit8 p1, p1, 0x8

    iput p1, p0, Lc/d/b/a/e/a/ep2;->zzb:I

    return-void
.end method


# virtual methods
.method public final u(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    add-int/lit8 p1, p1, -0x1

    const/4 p2, 0x1

    if-eqz p1, :cond_4

    const/4 p3, 0x5

    const/4 v0, 0x4

    const/4 v1, 0x3

    const/4 v2, 0x2

    if-eq p1, v2, :cond_3

    if-eq p1, v1, :cond_2

    const/4 p2, 0x0

    if-eq p1, v0, :cond_1

    if-eq p1, p3, :cond_0

    return-object p2

    :cond_0
    sget-object p1, Lc/d/b/a/e/a/ep2;->zzm:Lc/d/b/a/e/a/ep2;

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/dp2;

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/dp2;-><init>(Lc/d/b/a/e/a/do2;)V

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/ep2;

    invoke-direct {p1}, Lc/d/b/a/e/a/ep2;-><init>()V

    return-object p1

    :cond_3
    const/16 p1, 0xc

    new-array p1, p1, [Ljava/lang/Object;

    const/4 v3, 0x0

    const-string v4, "zzb"

    aput-object v4, p1, v3

    const-string v3, "zze"

    aput-object v3, p1, p2

    const-string p2, "zzf"

    aput-object p2, p1, v2

    const-string p2, "zzg"

    aput-object p2, p1, v1

    const-string p2, "zzh"

    aput-object p2, p1, v0

    const-string p2, "zzi"

    aput-object p2, p1, p3

    const/4 p2, 0x6

    const-string p3, "zzj"

    aput-object p3, p1, p2

    const/4 p2, 0x7

    sget-object p3, Lc/d/b/a/e/a/jp2;->a:Lc/d/b/a/e/a/a52;

    aput-object p3, p1, p2

    const/16 p2, 0x8

    const-string v0, "zzk"

    aput-object v0, p1, p2

    const/16 p2, 0x9

    aput-object p3, p1, p2

    const/16 p2, 0xa

    const-string v0, "zzl"

    aput-object v0, p1, p2

    const/16 p2, 0xb

    aput-object p3, p1, p2

    sget-object p2, Lc/d/b/a/e/a/ep2;->zzm:Lc/d/b/a/e/a/ep2;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0001\u0008\u0000\u0001\u0001\u0008\u0008\u0000\u0000\u0000\u0001\u1008\u0000\u0002\u1009\u0001\u0003\u1004\u0002\u0004\u1009\u0003\u0005\u1004\u0004\u0006\u100c\u0005\u0007\u100c\u0006\u0008\u100c\u0007"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method
