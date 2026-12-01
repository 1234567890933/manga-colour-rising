.class public final Lc/d/b/a/e/a/s82;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/s82;",
        "Lc/d/b/a/e/a/p82;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzh:Lc/d/b/a/e/a/s82;


# instance fields
.field private zzb:I

.field private zze:I

.field private zzf:Ljava/lang/String;

.field private zzg:Lc/d/b/a/e/a/x32;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/s82;

    invoke-direct {v0}, Lc/d/b/a/e/a/s82;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/s82;->zzh:Lc/d/b/a/e/a/s82;

    const-class v1, Lc/d/b/a/e/a/s82;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lc/d/b/a/e/a/s82;->zzf:Ljava/lang/String;

    sget-object v0, Lc/d/b/a/e/a/x32;->c:Lc/d/b/a/e/a/x32;

    iput-object v0, p0, Lc/d/b/a/e/a/s82;->zzg:Lc/d/b/a/e/a/x32;

    return-void
.end method

.method public static v()Lc/d/b/a/e/a/p82;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/s82;->zzh:Lc/d/b/a/e/a/s82;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x42;->o()Lc/d/b/a/e/a/u42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/p82;

    return-object v0
.end method

.method public static synthetic w()Lc/d/b/a/e/a/s82;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/s82;->zzh:Lc/d/b/a/e/a/s82;

    return-object v0
.end method

.method public static x(Lc/d/b/a/e/a/s82;Lc/d/b/a/e/a/r82;)V
    .locals 0

    .line 1
    iget p1, p1, Lc/d/b/a/e/a/r82;->b:I

    .line 2
    iput p1, p0, Lc/d/b/a/e/a/s82;->zze:I

    iget p1, p0, Lc/d/b/a/e/a/s82;->zzb:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Lc/d/b/a/e/a/s82;->zzb:I

    return-void
.end method

.method public static synthetic y(Lc/d/b/a/e/a/s82;)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/s82;->zzb:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lc/d/b/a/e/a/s82;->zzb:I

    const-string v0, "image/png"

    iput-object v0, p0, Lc/d/b/a/e/a/s82;->zzf:Ljava/lang/String;

    return-void
.end method

.method public static synthetic z(Lc/d/b/a/e/a/s82;Lc/d/b/a/e/a/x32;)V
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lc/d/b/a/e/a/s82;->zzb:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lc/d/b/a/e/a/s82;->zzb:I

    iput-object p1, p0, Lc/d/b/a/e/a/s82;->zzg:Lc/d/b/a/e/a/x32;

    return-void
.end method


# virtual methods
.method public final u(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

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
    sget-object p1, Lc/d/b/a/e/a/s82;->zzh:Lc/d/b/a/e/a/s82;

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/p82;

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/p82;-><init>(Lc/d/b/a/e/a/y72;)V

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/s82;

    invoke-direct {p1}, Lc/d/b/a/e/a/s82;-><init>()V

    return-object p1

    :cond_3
    new-array p1, p3, [Ljava/lang/Object;

    const/4 p3, 0x0

    const-string v3, "zzb"

    aput-object v3, p1, p3

    const-string p3, "zze"

    aput-object p3, p1, p2

    sget-object p2, Lc/d/b/a/e/a/q82;->a:Lc/d/b/a/e/a/a52;

    aput-object p2, p1, v2

    const-string p2, "zzf"

    aput-object p2, p1, v1

    const-string p2, "zzg"

    aput-object p2, p1, v0

    sget-object p2, Lc/d/b/a/e/a/s82;->zzh:Lc/d/b/a/e/a/s82;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u100c\u0000\u0002\u1008\u0001\u0003\u100a\u0002"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method
