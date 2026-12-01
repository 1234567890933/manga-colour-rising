.class public final Lc/d/b/a/e/a/np2;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/np2;",
        "Lc/d/b/a/e/a/lp2;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzr:Lc/d/b/a/e/a/np2;


# instance fields
.field private zzb:I

.field private zze:I

.field private zzf:Ljava/lang/String;

.field private zzg:I

.field private zzh:I

.field private zzi:Lc/d/b/a/e/a/vq2;

.field private zzj:Lc/d/b/a/e/a/e52;

.field private zzk:Lc/d/b/a/e/a/ep2;

.field private zzl:Lc/d/b/a/e/a/ip2;

.field private zzm:Lc/d/b/a/e/a/zp2;

.field private zzn:Lc/d/b/a/e/a/ho2;

.field private zzo:Lc/d/b/a/e/a/iq2;

.field private zzp:Lc/d/b/a/e/a/sr2;

.field private zzq:Lc/d/b/a/e/a/so2;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/np2;

    invoke-direct {v0}, Lc/d/b/a/e/a/np2;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/np2;->zzr:Lc/d/b/a/e/a/np2;

    const-class v1, Lc/d/b/a/e/a/np2;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lc/d/b/a/e/a/np2;->zzf:Ljava/lang/String;

    const/16 v0, 0x3e8

    iput v0, p0, Lc/d/b/a/e/a/np2;->zzh:I

    .line 1
    sget-object v0, Lc/d/b/a/e/a/r52;->e:Lc/d/b/a/e/a/r52;

    .line 2
    iput-object v0, p0, Lc/d/b/a/e/a/np2;->zzj:Lc/d/b/a/e/a/e52;

    return-void
.end method

.method public static synthetic A(Lc/d/b/a/e/a/np2;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lc/d/b/a/e/a/np2;->zzb:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lc/d/b/a/e/a/np2;->zzb:I

    iput-object p1, p0, Lc/d/b/a/e/a/np2;->zzf:Ljava/lang/String;

    return-void
.end method

.method public static B(Lc/d/b/a/e/a/np2;Ljava/lang/Iterable;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/np2;->zzj:Lc/d/b/a/e/a/e52;

    move-object v1, v0

    check-cast v1, Lc/d/b/a/e/a/i32;

    .line 1
    iget-boolean v1, v1, Lc/d/b/a/e/a/i32;->b:Z

    if-nez v1, :cond_1

    .line 2
    check-cast v0, Lc/d/b/a/e/a/r52;

    .line 3
    iget v1, v0, Lc/d/b/a/e/a/r52;->d:I

    if-nez v1, :cond_0

    const/16 v1, 0xa

    goto :goto_0

    :cond_0
    add-int/2addr v1, v1

    .line 4
    :goto_0
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/r52;->g(I)Lc/d/b/a/e/a/e52;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/np2;->zzj:Lc/d/b/a/e/a/e52;

    :cond_1
    iget-object p0, p0, Lc/d/b/a/e/a/np2;->zzj:Lc/d/b/a/e/a/e52;

    invoke-static {p1, p0}, Lc/d/b/a/e/a/h32;->h(Ljava/lang/Iterable;Ljava/util/List;)V

    return-void
.end method

.method public static C(Lc/d/b/a/e/a/np2;)V
    .locals 1

    .line 1
    sget-object v0, Lc/d/b/a/e/a/r52;->e:Lc/d/b/a/e/a/r52;

    .line 2
    iput-object v0, p0, Lc/d/b/a/e/a/np2;->zzj:Lc/d/b/a/e/a/e52;

    return-void
.end method

.method public static synthetic D(Lc/d/b/a/e/a/np2;Lc/d/b/a/e/a/ep2;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/np2;->zzk:Lc/d/b/a/e/a/ep2;

    iget p1, p0, Lc/d/b/a/e/a/np2;->zzb:I

    or-int/lit8 p1, p1, 0x20

    iput p1, p0, Lc/d/b/a/e/a/np2;->zzb:I

    return-void
.end method

.method public static synthetic F(Lc/d/b/a/e/a/np2;Lc/d/b/a/e/a/ho2;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/np2;->zzn:Lc/d/b/a/e/a/ho2;

    iget p1, p0, Lc/d/b/a/e/a/np2;->zzb:I

    or-int/lit16 p1, p1, 0x100

    iput p1, p0, Lc/d/b/a/e/a/np2;->zzb:I

    return-void
.end method

.method public static synthetic G(Lc/d/b/a/e/a/np2;Lc/d/b/a/e/a/iq2;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lc/d/b/a/e/a/np2;->zzo:Lc/d/b/a/e/a/iq2;

    iget p1, p0, Lc/d/b/a/e/a/np2;->zzb:I

    or-int/lit16 p1, p1, 0x200

    iput p1, p0, Lc/d/b/a/e/a/np2;->zzb:I

    return-void
.end method

.method public static synthetic H(Lc/d/b/a/e/a/np2;Lc/d/b/a/e/a/sr2;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lc/d/b/a/e/a/np2;->zzp:Lc/d/b/a/e/a/sr2;

    iget p1, p0, Lc/d/b/a/e/a/np2;->zzb:I

    or-int/lit16 p1, p1, 0x400

    iput p1, p0, Lc/d/b/a/e/a/np2;->zzb:I

    return-void
.end method

.method public static synthetic I(Lc/d/b/a/e/a/np2;Lc/d/b/a/e/a/so2;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lc/d/b/a/e/a/np2;->zzq:Lc/d/b/a/e/a/so2;

    iget p1, p0, Lc/d/b/a/e/a/np2;->zzb:I

    or-int/lit16 p1, p1, 0x800

    iput p1, p0, Lc/d/b/a/e/a/np2;->zzb:I

    return-void
.end method

.method public static y()Lc/d/b/a/e/a/lp2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/np2;->zzr:Lc/d/b/a/e/a/np2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x42;->o()Lc/d/b/a/e/a/u42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/lp2;

    return-object v0
.end method

.method public static synthetic z()Lc/d/b/a/e/a/np2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/np2;->zzr:Lc/d/b/a/e/a/np2;

    return-object v0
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
    sget-object p1, Lc/d/b/a/e/a/np2;->zzr:Lc/d/b/a/e/a/np2;

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/lp2;

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/lp2;-><init>(Lc/d/b/a/e/a/do2;)V

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/np2;

    invoke-direct {p1}, Lc/d/b/a/e/a/np2;-><init>()V

    return-object p1

    :cond_3
    const/16 p1, 0xf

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

    sget-object p2, Lc/d/b/a/e/a/jp2;->a:Lc/d/b/a/e/a/a52;

    aput-object p2, p1, p3

    const/4 p2, 0x6

    const-string p3, "zzi"

    aput-object p3, p1, p2

    const/4 p2, 0x7

    const-string p3, "zzj"

    aput-object p3, p1, p2

    const/16 p2, 0x8

    const-string p3, "zzk"

    aput-object p3, p1, p2

    const/16 p2, 0x9

    const-string p3, "zzl"

    aput-object p3, p1, p2

    const/16 p2, 0xa

    const-string p3, "zzm"

    aput-object p3, p1, p2

    const/16 p2, 0xb

    const-string p3, "zzn"

    aput-object p3, p1, p2

    const/16 p2, 0xc

    const-string p3, "zzo"

    aput-object p3, p1, p2

    const/16 p2, 0xd

    const-string p3, "zzp"

    aput-object p3, p1, p2

    const/16 p2, 0xe

    const-string p3, "zzq"

    aput-object p3, p1, p2

    sget-object p2, Lc/d/b/a/e/a/np2;->zzr:Lc/d/b/a/e/a/np2;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0001\r\u0000\u0001\t\u0015\r\u0000\u0001\u0000\t\u1004\u0000\n\u1008\u0001\u000b\u100b\u0002\u000c\u100c\u0003\r\u1009\u0004\u000e\u0015\u000f\u1009\u0005\u0010\u1009\u0006\u0011\u1009\u0007\u0012\u1009\u0008\u0013\u1009\t\u0014\u1009\n\u0015\u1009\u000b"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method

.method public final v()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/np2;->zzf:Ljava/lang/String;

    return-object v0
.end method

.method public final w()Lc/d/b/a/e/a/ep2;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/np2;->zzk:Lc/d/b/a/e/a/ep2;

    if-nez v0, :cond_0

    invoke-static {}, Lc/d/b/a/e/a/ep2;->v()Lc/d/b/a/e/a/ep2;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final x()Lc/d/b/a/e/a/ho2;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/np2;->zzn:Lc/d/b/a/e/a/ho2;

    if-nez v0, :cond_0

    invoke-static {}, Lc/d/b/a/e/a/ho2;->w()Lc/d/b/a/e/a/ho2;

    move-result-object v0

    :cond_0
    return-object v0
.end method
