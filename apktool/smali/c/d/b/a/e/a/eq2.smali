.class public final Lc/d/b/a/e/a/eq2;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/eq2;",
        "Lc/d/b/a/e/a/dq2;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzj:Lc/d/b/a/e/a/c52;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/c52<",
            "Ljava/lang/Integer;",
            "Lc/d/b/a/e/a/uo2;",
            ">;"
        }
    .end annotation
.end field

.field private static final zzr:Lc/d/b/a/e/a/eq2;


# instance fields
.field private zzb:I

.field private zze:J

.field private zzf:I

.field private zzg:J

.field private zzh:J

.field private zzi:Lc/d/b/a/e/a/b52;

.field private zzk:Lc/d/b/a/e/a/zp2;

.field private zzl:I

.field private zzm:I

.field private zzn:I

.field private zzo:I

.field private zzp:I

.field private zzq:I


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/cq2;

    invoke-direct {v0}, Lc/d/b/a/e/a/cq2;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/eq2;->zzj:Lc/d/b/a/e/a/c52;

    new-instance v0, Lc/d/b/a/e/a/eq2;

    invoke-direct {v0}, Lc/d/b/a/e/a/eq2;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/eq2;->zzr:Lc/d/b/a/e/a/eq2;

    const-class v1, Lc/d/b/a/e/a/eq2;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    .line 1
    sget-object v0, Lc/d/b/a/e/a/y42;->e:Lc/d/b/a/e/a/y42;

    .line 2
    iput-object v0, p0, Lc/d/b/a/e/a/eq2;->zzi:Lc/d/b/a/e/a/b52;

    return-void
.end method

.method public static K([B)Lc/d/b/a/e/a/eq2;
    .locals 4

    sget-object v0, Lc/d/b/a/e/a/eq2;->zzr:Lc/d/b/a/e/a/eq2;

    .line 1
    array-length v1, p0

    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v2

    const/4 v3, 0x0

    invoke-static {v0, p0, v3, v1, v2}, Lc/d/b/a/e/a/x42;->m(Lc/d/b/a/e/a/x42;[BIILc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/x42;

    move-result-object p0

    invoke-static {p0}, Lc/d/b/a/e/a/x42;->i(Lc/d/b/a/e/a/x42;)Lc/d/b/a/e/a/x42;

    .line 2
    check-cast p0, Lc/d/b/a/e/a/eq2;

    return-object p0
.end method

.method public static L()Lc/d/b/a/e/a/dq2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/eq2;->zzr:Lc/d/b/a/e/a/eq2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x42;->o()Lc/d/b/a/e/a/u42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/dq2;

    return-object v0
.end method

.method public static synthetic M()Lc/d/b/a/e/a/eq2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/eq2;->zzr:Lc/d/b/a/e/a/eq2;

    return-object v0
.end method

.method public static synthetic N(Lc/d/b/a/e/a/eq2;J)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    iput-wide p1, p0, Lc/d/b/a/e/a/eq2;->zze:J

    return-void
.end method

.method public static O(Lc/d/b/a/e/a/eq2;Lc/d/b/a/e/a/kp2;)V
    .locals 0

    .line 1
    iget p1, p1, Lc/d/b/a/e/a/kp2;->b:I

    .line 2
    iput p1, p0, Lc/d/b/a/e/a/eq2;->zzf:I

    iget p1, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    return-void
.end method

.method public static synthetic P(Lc/d/b/a/e/a/eq2;J)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    iput-wide p1, p0, Lc/d/b/a/e/a/eq2;->zzg:J

    return-void
.end method

.method public static synthetic Q(Lc/d/b/a/e/a/eq2;J)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    iput-wide p1, p0, Lc/d/b/a/e/a/eq2;->zzh:J

    return-void
.end method

.method public static R(Lc/d/b/a/e/a/eq2;Ljava/lang/Iterable;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/eq2;->zzi:Lc/d/b/a/e/a/b52;

    move-object v1, v0

    check-cast v1, Lc/d/b/a/e/a/i32;

    .line 1
    iget-boolean v1, v1, Lc/d/b/a/e/a/i32;->b:Z

    if-nez v1, :cond_0

    .line 2
    invoke-static {v0}, Lc/d/b/a/e/a/x42;->k(Lc/d/b/a/e/a/b52;)Lc/d/b/a/e/a/b52;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/eq2;->zzi:Lc/d/b/a/e/a/b52;

    :cond_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/uo2;

    iget-object v1, p0, Lc/d/b/a/e/a/eq2;->zzi:Lc/d/b/a/e/a/b52;

    .line 3
    iget v0, v0, Lc/d/b/a/e/a/uo2;->b:I

    .line 4
    check-cast v1, Lc/d/b/a/e/a/y42;

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/y42;->k(I)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static synthetic S(Lc/d/b/a/e/a/eq2;Lc/d/b/a/e/a/zp2;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lc/d/b/a/e/a/eq2;->zzk:Lc/d/b/a/e/a/zp2;

    iget p1, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    or-int/lit8 p1, p1, 0x10

    iput p1, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    return-void
.end method

.method public static T(Lc/d/b/a/e/a/eq2;Lc/d/b/a/e/a/kp2;)V
    .locals 0

    .line 1
    iget p1, p1, Lc/d/b/a/e/a/kp2;->b:I

    .line 2
    iput p1, p0, Lc/d/b/a/e/a/eq2;->zzl:I

    iget p1, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    or-int/lit8 p1, p1, 0x20

    iput p1, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    return-void
.end method

.method public static U(Lc/d/b/a/e/a/eq2;Lc/d/b/a/e/a/kp2;)V
    .locals 0

    .line 1
    iget p1, p1, Lc/d/b/a/e/a/kp2;->b:I

    .line 2
    iput p1, p0, Lc/d/b/a/e/a/eq2;->zzm:I

    iget p1, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    or-int/lit8 p1, p1, 0x40

    iput p1, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    return-void
.end method

.method public static V(Lc/d/b/a/e/a/eq2;Lc/d/b/a/e/a/kp2;)V
    .locals 0

    .line 1
    iget p1, p1, Lc/d/b/a/e/a/kp2;->b:I

    .line 2
    iput p1, p0, Lc/d/b/a/e/a/eq2;->zzn:I

    iget p1, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    or-int/lit16 p1, p1, 0x80

    iput p1, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    return-void
.end method

.method public static synthetic W(Lc/d/b/a/e/a/eq2;I)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    or-int/lit16 v0, v0, 0x100

    iput v0, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    iput p1, p0, Lc/d/b/a/e/a/eq2;->zzo:I

    return-void
.end method

.method public static v(Lc/d/b/a/e/a/eq2;Lc/d/b/a/e/a/kp2;)V
    .locals 0

    .line 1
    iget p1, p1, Lc/d/b/a/e/a/kp2;->b:I

    .line 2
    iput p1, p0, Lc/d/b/a/e/a/eq2;->zzp:I

    iget p1, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    or-int/lit16 p1, p1, 0x200

    iput p1, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    return-void
.end method

.method public static w(Lc/d/b/a/e/a/eq2;Lc/d/b/a/e/a/hq2;)V
    .locals 0

    .line 1
    iget p1, p1, Lc/d/b/a/e/a/hq2;->b:I

    .line 2
    iput p1, p0, Lc/d/b/a/e/a/eq2;->zzq:I

    iget p1, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    or-int/lit16 p1, p1, 0x400

    iput p1, p0, Lc/d/b/a/e/a/eq2;->zzb:I

    return-void
.end method


# virtual methods
.method public final A()J
    .locals 2

    iget-wide v0, p0, Lc/d/b/a/e/a/eq2;->zzh:J

    return-wide v0
.end method

.method public final B()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/uo2;",
            ">;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/d52;

    iget-object v1, p0, Lc/d/b/a/e/a/eq2;->zzi:Lc/d/b/a/e/a/b52;

    sget-object v2, Lc/d/b/a/e/a/eq2;->zzj:Lc/d/b/a/e/a/c52;

    invoke-direct {v0, v1, v2}, Lc/d/b/a/e/a/d52;-><init>(Ljava/util/List;Lc/d/b/a/e/a/c52;)V

    return-object v0
.end method

.method public final C()Lc/d/b/a/e/a/zp2;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/eq2;->zzk:Lc/d/b/a/e/a/zp2;

    if-nez v0, :cond_0

    invoke-static {}, Lc/d/b/a/e/a/zp2;->A()Lc/d/b/a/e/a/zp2;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final D()Lc/d/b/a/e/a/kp2;
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/eq2;->zzl:I

    invoke-static {v0}, Lc/d/b/a/e/a/kp2;->d(I)Lc/d/b/a/e/a/kp2;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/kp2;->c:Lc/d/b/a/e/a/kp2;

    :cond_0
    return-object v0
.end method

.method public final F()Lc/d/b/a/e/a/kp2;
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/eq2;->zzm:I

    invoke-static {v0}, Lc/d/b/a/e/a/kp2;->d(I)Lc/d/b/a/e/a/kp2;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/kp2;->c:Lc/d/b/a/e/a/kp2;

    :cond_0
    return-object v0
.end method

.method public final G()Lc/d/b/a/e/a/kp2;
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/eq2;->zzn:I

    invoke-static {v0}, Lc/d/b/a/e/a/kp2;->d(I)Lc/d/b/a/e/a/kp2;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/kp2;->c:Lc/d/b/a/e/a/kp2;

    :cond_0
    return-object v0
.end method

.method public final H()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/eq2;->zzo:I

    return v0
.end method

.method public final I()Lc/d/b/a/e/a/kp2;
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/eq2;->zzp:I

    invoke-static {v0}, Lc/d/b/a/e/a/kp2;->d(I)Lc/d/b/a/e/a/kp2;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/kp2;->c:Lc/d/b/a/e/a/kp2;

    :cond_0
    return-object v0
.end method

.method public final J()Lc/d/b/a/e/a/hq2;
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/eq2;->zzq:I

    invoke-static {v0}, Lc/d/b/a/e/a/hq2;->d(I)Lc/d/b/a/e/a/hq2;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/hq2;->c:Lc/d/b/a/e/a/hq2;

    :cond_0
    return-object v0
.end method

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
    sget-object p1, Lc/d/b/a/e/a/eq2;->zzr:Lc/d/b/a/e/a/eq2;

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/dq2;

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/dq2;-><init>(Lc/d/b/a/e/a/do2;)V

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/eq2;

    invoke-direct {p1}, Lc/d/b/a/e/a/eq2;-><init>()V

    return-object p1

    :cond_3
    const/16 p1, 0x14

    new-array p1, p1, [Ljava/lang/Object;

    const/4 v3, 0x0

    const-string v4, "zzb"

    aput-object v4, p1, v3

    const-string v3, "zze"

    aput-object v3, p1, p2

    const-string p2, "zzf"

    aput-object p2, p1, v2

    sget-object p2, Lc/d/b/a/e/a/jp2;->a:Lc/d/b/a/e/a/a52;

    aput-object p2, p1, v1

    const-string v1, "zzg"

    aput-object v1, p1, v0

    const-string v0, "zzh"

    aput-object v0, p1, p3

    const/4 p3, 0x6

    const-string v0, "zzi"

    aput-object v0, p1, p3

    const/4 p3, 0x7

    sget-object v0, Lc/d/b/a/e/a/to2;->a:Lc/d/b/a/e/a/a52;

    aput-object v0, p1, p3

    const/16 p3, 0x8

    const-string v0, "zzk"

    aput-object v0, p1, p3

    const/16 p3, 0x9

    const-string v0, "zzl"

    aput-object v0, p1, p3

    const/16 p3, 0xa

    aput-object p2, p1, p3

    const/16 p3, 0xb

    const-string v0, "zzm"

    aput-object v0, p1, p3

    const/16 p3, 0xc

    aput-object p2, p1, p3

    const/16 p3, 0xd

    const-string v0, "zzn"

    aput-object v0, p1, p3

    const/16 p3, 0xe

    aput-object p2, p1, p3

    const/16 p3, 0xf

    const-string v0, "zzo"

    aput-object v0, p1, p3

    const/16 p3, 0x10

    const-string v0, "zzp"

    aput-object v0, p1, p3

    const/16 p3, 0x11

    aput-object p2, p1, p3

    const/16 p2, 0x12

    const-string p3, "zzq"

    aput-object p3, p1, p2

    const/16 p2, 0x13

    sget-object p3, Lc/d/b/a/e/a/gq2;->a:Lc/d/b/a/e/a/a52;

    aput-object p3, p1, p2

    sget-object p2, Lc/d/b/a/e/a/eq2;->zzr:Lc/d/b/a/e/a/eq2;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0001\u000c\u0000\u0001\u0001\u000c\u000c\u0000\u0001\u0000\u0001\u1002\u0000\u0002\u100c\u0001\u0003\u1002\u0002\u0004\u1002\u0003\u0005\u001e\u0006\u1009\u0004\u0007\u100c\u0005\u0008\u100c\u0006\t\u100c\u0007\n\u1004\u0008\u000b\u100c\t\u000c\u100c\n"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method

.method public final x()J
    .locals 2

    iget-wide v0, p0, Lc/d/b/a/e/a/eq2;->zze:J

    return-wide v0
.end method

.method public final y()Lc/d/b/a/e/a/kp2;
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/eq2;->zzf:I

    invoke-static {v0}, Lc/d/b/a/e/a/kp2;->d(I)Lc/d/b/a/e/a/kp2;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/kp2;->c:Lc/d/b/a/e/a/kp2;

    :cond_0
    return-object v0
.end method

.method public final z()J
    .locals 2

    iget-wide v0, p0, Lc/d/b/a/e/a/eq2;->zzg:J

    return-wide v0
.end method
