.class public final Lc/d/b/a/e/a/wz0;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/wz0;",
        "Lc/d/b/a/e/a/wy0;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzk:Lc/d/b/a/e/a/wz0;


# instance fields
.field private zzb:I

.field private zze:J

.field private zzf:J

.field private zzg:J

.field private zzh:J

.field private zzi:J

.field private zzj:J


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/wz0;

    invoke-direct {v0}, Lc/d/b/a/e/a/wz0;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/wz0;->zzk:Lc/d/b/a/e/a/wz0;

    const-class v1, Lc/d/b/a/e/a/wz0;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lc/d/b/a/e/a/wz0;->zze:J

    iput-wide v0, p0, Lc/d/b/a/e/a/wz0;->zzf:J

    iput-wide v0, p0, Lc/d/b/a/e/a/wz0;->zzg:J

    iput-wide v0, p0, Lc/d/b/a/e/a/wz0;->zzh:J

    iput-wide v0, p0, Lc/d/b/a/e/a/wz0;->zzi:J

    iput-wide v0, p0, Lc/d/b/a/e/a/wz0;->zzj:J

    return-void
.end method

.method public static synthetic A(Lc/d/b/a/e/a/wz0;J)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/wz0;->zzb:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, Lc/d/b/a/e/a/wz0;->zzb:I

    iput-wide p1, p0, Lc/d/b/a/e/a/wz0;->zzj:J

    return-void
.end method

.method public static v()Lc/d/b/a/e/a/wy0;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/wz0;->zzk:Lc/d/b/a/e/a/wz0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x42;->o()Lc/d/b/a/e/a/u42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/wy0;

    return-object v0
.end method

.method public static synthetic w()Lc/d/b/a/e/a/wz0;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/wz0;->zzk:Lc/d/b/a/e/a/wz0;

    return-object v0
.end method

.method public static synthetic x(Lc/d/b/a/e/a/wz0;J)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/wz0;->zzb:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lc/d/b/a/e/a/wz0;->zzb:I

    iput-wide p1, p0, Lc/d/b/a/e/a/wz0;->zzg:J

    return-void
.end method

.method public static synthetic y(Lc/d/b/a/e/a/wz0;J)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/wz0;->zzb:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lc/d/b/a/e/a/wz0;->zzb:I

    iput-wide p1, p0, Lc/d/b/a/e/a/wz0;->zzh:J

    return-void
.end method

.method public static synthetic z(Lc/d/b/a/e/a/wz0;J)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/wz0;->zzb:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, Lc/d/b/a/e/a/wz0;->zzb:I

    iput-wide p1, p0, Lc/d/b/a/e/a/wz0;->zzi:J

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
    sget-object p1, Lc/d/b/a/e/a/wz0;->zzk:Lc/d/b/a/e/a/wz0;

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/wy0;

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/wy0;-><init>(Lc/d/b/a/e/a/xk0;)V

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/wz0;

    invoke-direct {p1}, Lc/d/b/a/e/a/wz0;-><init>()V

    return-object p1

    :cond_3
    const/4 p1, 0x7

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

    sget-object p2, Lc/d/b/a/e/a/wz0;->zzk:Lc/d/b/a/e/a/wz0;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u1002\u0000\u0002\u1002\u0001\u0003\u1002\u0002\u0004\u1002\u0003\u0005\u1002\u0004\u0006\u1002\u0005"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method
