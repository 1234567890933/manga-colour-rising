.class public final Lc/d/b/a/e/a/sc2;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/sc2;",
        "Lc/d/b/a/e/a/rc2;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzj:Lc/d/b/a/e/a/sc2;


# instance fields
.field private zzb:I

.field private zze:Ljava/lang/String;

.field private zzf:Ljava/lang/String;

.field private zzg:J

.field private zzh:J

.field private zzi:J


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/sc2;

    invoke-direct {v0}, Lc/d/b/a/e/a/sc2;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/sc2;->zzj:Lc/d/b/a/e/a/sc2;

    const-class v1, Lc/d/b/a/e/a/sc2;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lc/d/b/a/e/a/sc2;->zze:Ljava/lang/String;

    iput-object v0, p0, Lc/d/b/a/e/a/sc2;->zzf:Ljava/lang/String;

    return-void
.end method

.method public static A(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/sc2;
    .locals 4

    sget-object v0, Lc/d/b/a/e/a/sc2;->zzj:Lc/d/b/a/e/a/sc2;

    .line 1
    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v1

    :try_start_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/x32;->z()Lc/d/b/a/e/a/a42;

    move-result-object p0

    const/4 v2, 0x4

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3, v3}, Lc/d/b/a/e/a/sc2;->u(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/x42;
    :try_end_0
    .catch Lc/d/b/a/e/a/j52; {:try_start_0 .. :try_end_0} :catch_3

    .line 2
    :try_start_1
    sget-object v2, Lc/d/b/a/e/a/j62;->c:Lc/d/b/a/e/a/j62;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v2, v3}, Lc/d/b/a/e/a/j62;->a(Ljava/lang/Class;)Lc/d/b/a/e/a/r62;

    move-result-object v2

    .line 4
    iget-object v3, p0, Lc/d/b/a/e/a/a42;->b:Lc/d/b/a/e/a/b42;

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    new-instance v3, Lc/d/b/a/e/a/b42;

    invoke-direct {v3, p0}, Lc/d/b/a/e/a/b42;-><init>(Lc/d/b/a/e/a/a42;)V

    .line 5
    :goto_0
    invoke-interface {v2, v0, v3, v1}, Lc/d/b/a/e/a/r62;->i(Ljava/lang/Object;Lc/d/b/a/e/a/b42;Lc/d/b/a/e/a/k42;)V

    invoke-interface {v2, v0}, Lc/d/b/a/e/a/r62;->h(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    const/4 v1, 0x0

    :try_start_2
    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/a42;->g(I)V
    :try_end_2
    .catch Lc/d/b/a/e/a/j52; {:try_start_2 .. :try_end_2} :catch_0

    invoke-static {v0}, Lc/d/b/a/e/a/x42;->i(Lc/d/b/a/e/a/x42;)Lc/d/b/a/e/a/x42;

    invoke-static {v0}, Lc/d/b/a/e/a/x42;->i(Lc/d/b/a/e/a/x42;)Lc/d/b/a/e/a/x42;

    .line 6
    check-cast v0, Lc/d/b/a/e/a/sc2;

    return-object v0

    :catch_0
    move-exception p0

    .line 7
    :try_start_3
    throw p0

    :catch_1
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/RuntimeException;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    instance-of v0, v0, Lc/d/b/a/e/a/j52;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Ljava/lang/RuntimeException;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    check-cast p0, Lc/d/b/a/e/a/j52;

    throw p0

    :cond_1
    throw p0

    :catch_2
    move-exception p0

    invoke-virtual {p0}, Ljava/io/IOException;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    instance-of v0, v0, Lc/d/b/a/e/a/j52;

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Ljava/io/IOException;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    check-cast p0, Lc/d/b/a/e/a/j52;

    throw p0

    :cond_2
    new-instance v0, Lc/d/b/a/e/a/j52;

    invoke-virtual {p0}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/j52;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_3
    .catch Lc/d/b/a/e/a/j52; {:try_start_3 .. :try_end_3} :catch_3

    :catch_3
    move-exception p0

    throw p0
.end method

.method public static B(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/sc2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/sc2;->zzj:Lc/d/b/a/e/a/sc2;

    invoke-static {v0, p0, p1}, Lc/d/b/a/e/a/x42;->n(Lc/d/b/a/e/a/x42;Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/x42;

    move-result-object p0

    check-cast p0, Lc/d/b/a/e/a/sc2;

    return-object p0
.end method

.method public static C()Lc/d/b/a/e/a/rc2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/sc2;->zzj:Lc/d/b/a/e/a/sc2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x42;->o()Lc/d/b/a/e/a/u42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/rc2;

    return-object v0
.end method

.method public static D()Lc/d/b/a/e/a/sc2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/sc2;->zzj:Lc/d/b/a/e/a/sc2;

    return-object v0
.end method

.method public static synthetic F()Lc/d/b/a/e/a/sc2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/sc2;->zzj:Lc/d/b/a/e/a/sc2;

    return-object v0
.end method

.method public static synthetic G(Lc/d/b/a/e/a/sc2;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lc/d/b/a/e/a/sc2;->zzb:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lc/d/b/a/e/a/sc2;->zzb:I

    iput-object p1, p0, Lc/d/b/a/e/a/sc2;->zze:Ljava/lang/String;

    return-void
.end method

.method public static synthetic H(Lc/d/b/a/e/a/sc2;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lc/d/b/a/e/a/sc2;->zzb:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lc/d/b/a/e/a/sc2;->zzb:I

    iput-object p1, p0, Lc/d/b/a/e/a/sc2;->zzf:Ljava/lang/String;

    return-void
.end method

.method public static synthetic I(Lc/d/b/a/e/a/sc2;J)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/sc2;->zzb:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lc/d/b/a/e/a/sc2;->zzb:I

    iput-wide p1, p0, Lc/d/b/a/e/a/sc2;->zzg:J

    return-void
.end method

.method public static synthetic J(Lc/d/b/a/e/a/sc2;J)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/sc2;->zzb:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lc/d/b/a/e/a/sc2;->zzb:I

    iput-wide p1, p0, Lc/d/b/a/e/a/sc2;->zzh:J

    return-void
.end method

.method public static synthetic K(Lc/d/b/a/e/a/sc2;J)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/sc2;->zzb:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, Lc/d/b/a/e/a/sc2;->zzb:I

    iput-wide p1, p0, Lc/d/b/a/e/a/sc2;->zzi:J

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
    sget-object p1, Lc/d/b/a/e/a/sc2;->zzj:Lc/d/b/a/e/a/sc2;

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/rc2;

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/rc2;-><init>(Lc/d/b/a/e/a/qc2;)V

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/sc2;

    invoke-direct {p1}, Lc/d/b/a/e/a/sc2;-><init>()V

    return-object p1

    :cond_3
    const/4 p1, 0x6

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

    sget-object p2, Lc/d/b/a/e/a/sc2;->zzj:Lc/d/b/a/e/a/sc2;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u1008\u0000\u0002\u1008\u0001\u0003\u1003\u0002\u0004\u1003\u0003\u0005\u1003\u0004"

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

    iget-object v0, p0, Lc/d/b/a/e/a/sc2;->zze:Ljava/lang/String;

    return-object v0
.end method

.method public final w()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/sc2;->zzf:Ljava/lang/String;

    return-object v0
.end method

.method public final x()J
    .locals 2

    iget-wide v0, p0, Lc/d/b/a/e/a/sc2;->zzg:J

    return-wide v0
.end method

.method public final y()J
    .locals 2

    iget-wide v0, p0, Lc/d/b/a/e/a/sc2;->zzh:J

    return-wide v0
.end method

.method public final z()J
    .locals 2

    iget-wide v0, p0, Lc/d/b/a/e/a/sc2;->zzi:J

    return-wide v0
.end method
