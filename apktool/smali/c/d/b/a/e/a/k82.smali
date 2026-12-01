.class public final Lc/d/b/a/e/a/k82;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/k82;",
        "Lc/d/b/a/e/a/h82;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzk:Lc/d/b/a/e/a/k82;


# instance fields
.field private zzb:I

.field private zze:Lc/d/b/a/e/a/j82;

.field private zzf:Lc/d/b/a/e/a/f52;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/f52<",
            "Lc/d/b/a/e/a/g82;",
            ">;"
        }
    .end annotation
.end field

.field private zzg:Lc/d/b/a/e/a/x32;

.field private zzh:Lc/d/b/a/e/a/x32;

.field private zzi:I

.field private zzj:B


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/k82;

    invoke-direct {v0}, Lc/d/b/a/e/a/k82;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/k82;->zzk:Lc/d/b/a/e/a/k82;

    const-class v1, Lc/d/b/a/e/a/k82;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    const/4 v0, 0x2

    iput-byte v0, p0, Lc/d/b/a/e/a/k82;->zzj:B

    .line 1
    sget-object v0, Lc/d/b/a/e/a/k62;->e:Lc/d/b/a/e/a/k62;

    .line 2
    iput-object v0, p0, Lc/d/b/a/e/a/k82;->zzf:Lc/d/b/a/e/a/f52;

    sget-object v0, Lc/d/b/a/e/a/x32;->c:Lc/d/b/a/e/a/x32;

    iput-object v0, p0, Lc/d/b/a/e/a/k82;->zzg:Lc/d/b/a/e/a/x32;

    iput-object v0, p0, Lc/d/b/a/e/a/k82;->zzh:Lc/d/b/a/e/a/x32;

    return-void
.end method

.method public static v()Lc/d/b/a/e/a/h82;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/k82;->zzk:Lc/d/b/a/e/a/k82;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x42;->o()Lc/d/b/a/e/a/u42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/h82;

    return-object v0
.end method

.method public static synthetic w()Lc/d/b/a/e/a/k82;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/k82;->zzk:Lc/d/b/a/e/a/k82;

    return-object v0
.end method

.method public static synthetic x(Lc/d/b/a/e/a/k82;Lc/d/b/a/e/a/g82;)V
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lc/d/b/a/e/a/k82;->zzf:Lc/d/b/a/e/a/f52;

    invoke-interface {v0}, Lc/d/b/a/e/a/f52;->zza()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lc/d/b/a/e/a/x42;->l(Lc/d/b/a/e/a/f52;)Lc/d/b/a/e/a/f52;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/k82;->zzf:Lc/d/b/a/e/a/f52;

    :cond_0
    iget-object p0, p0, Lc/d/b/a/e/a/k82;->zzf:Lc/d/b/a/e/a/f52;

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method


# virtual methods
.method public final u(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    add-int/lit8 p1, p1, -0x1

    if-eqz p1, :cond_5

    const/4 p3, 0x1

    const/4 v0, 0x0

    const/4 v1, 0x5

    const/4 v2, 0x4

    const/4 v3, 0x3

    const/4 v4, 0x2

    if-eq p1, v4, :cond_4

    if-eq p1, v3, :cond_3

    const/4 v3, 0x0

    if-eq p1, v2, :cond_2

    if-eq p1, v1, :cond_1

    if-nez p2, :cond_0

    move p3, v0

    :cond_0
    iput-byte p3, p0, Lc/d/b/a/e/a/k82;->zzj:B

    return-object v3

    :cond_1
    sget-object p1, Lc/d/b/a/e/a/k82;->zzk:Lc/d/b/a/e/a/k82;

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/h82;

    invoke-direct {p1, v3}, Lc/d/b/a/e/a/h82;-><init>(Lc/d/b/a/e/a/y72;)V

    return-object p1

    :cond_3
    new-instance p1, Lc/d/b/a/e/a/k82;

    invoke-direct {p1}, Lc/d/b/a/e/a/k82;-><init>()V

    return-object p1

    :cond_4
    const/4 p1, 0x7

    new-array p1, p1, [Ljava/lang/Object;

    const-string p2, "zzb"

    aput-object p2, p1, v0

    const-string p2, "zze"

    aput-object p2, p1, p3

    const-string p2, "zzf"

    aput-object p2, p1, v4

    const-class p2, Lc/d/b/a/e/a/g82;

    aput-object p2, p1, v3

    const-string p2, "zzg"

    aput-object p2, p1, v2

    const-string p2, "zzh"

    aput-object p2, p1, v1

    const/4 p2, 0x6

    const-string p3, "zzi"

    aput-object p3, p1, p2

    sget-object p2, Lc/d/b/a/e/a/k82;->zzk:Lc/d/b/a/e/a/k82;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0001\u0001\u1009\u0000\u0002\u041b\u0003\u100a\u0001\u0004\u100a\u0002\u0005\u1004\u0003"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_5
    iget-byte p1, p0, Lc/d/b/a/e/a/k82;->zzj:B

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method
