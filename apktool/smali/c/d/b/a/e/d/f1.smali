.class public final Lc/d/b/a/e/d/f1;
.super Lc/d/b/a/e/d/u4;
.source ""

# interfaces
.implements Lc/d/b/a/e/d/f6;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/d/b/a/e/d/f1$a;,
        Lc/d/b/a/e/d/f1$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/d/u4<",
        "Lc/d/b/a/e/d/f1;",
        "Lc/d/b/a/e/d/f1$a;",
        ">;",
        "Lc/d/b/a/e/d/f6;"
    }
.end annotation


# static fields
.field private static final zzf:Lc/d/b/a/e/d/f1;

.field private static volatile zzg:Lc/d/b/a/e/d/l6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/d/l6<",
            "Lc/d/b/a/e/d/f1;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private zzc:I

.field private zzd:I

.field private zze:Lc/d/b/a/e/d/b5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/d/b5<",
            "Lc/d/b/a/e/d/b1;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/d/f1;

    invoke-direct {v0}, Lc/d/b/a/e/d/f1;-><init>()V

    sput-object v0, Lc/d/b/a/e/d/f1;->zzf:Lc/d/b/a/e/d/f1;

    const-class v1, Lc/d/b/a/e/d/f1;

    invoke-static {v1, v0}, Lc/d/b/a/e/d/u4;->o(Ljava/lang/Class;Lc/d/b/a/e/d/u4;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/d/u4;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lc/d/b/a/e/d/f1;->zzd:I

    .line 1
    sget-object v0, Lc/d/b/a/e/d/o6;->e:Lc/d/b/a/e/d/o6;

    .line 2
    iput-object v0, p0, Lc/d/b/a/e/d/f1;->zze:Lc/d/b/a/e/d/b5;

    return-void
.end method

.method public static synthetic r()Lc/d/b/a/e/d/f1;
    .locals 1

    sget-object v0, Lc/d/b/a/e/d/f1;->zzf:Lc/d/b/a/e/d/f1;

    return-object v0
.end method


# virtual methods
.method public final m(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object p2, Lc/d/b/a/e/d/k1;->a:[I

    const/4 p3, 0x1

    sub-int/2addr p1, p3

    aget p1, p2, p1

    const/4 p2, 0x0

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    return-object p2

    :pswitch_1
    invoke-static {p3}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1

    :pswitch_2
    sget-object p1, Lc/d/b/a/e/d/f1;->zzg:Lc/d/b/a/e/d/l6;

    if-nez p1, :cond_1

    const-class p2, Lc/d/b/a/e/d/f1;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lc/d/b/a/e/d/f1;->zzg:Lc/d/b/a/e/d/l6;

    if-nez p1, :cond_0

    new-instance p1, Lc/d/b/a/e/d/u4$a;

    sget-object p3, Lc/d/b/a/e/d/f1;->zzf:Lc/d/b/a/e/d/f1;

    invoke-direct {p1, p3}, Lc/d/b/a/e/d/u4$a;-><init>(Lc/d/b/a/e/d/u4;)V

    sput-object p1, Lc/d/b/a/e/d/f1;->zzg:Lc/d/b/a/e/d/l6;

    :cond_0
    monitor-exit p2

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    :goto_0
    return-object p1

    :pswitch_3
    sget-object p1, Lc/d/b/a/e/d/f1;->zzf:Lc/d/b/a/e/d/f1;

    return-object p1

    :pswitch_4
    const/4 p1, 0x5

    new-array p1, p1, [Ljava/lang/Object;

    const/4 p2, 0x0

    const-string v0, "zzc"

    aput-object v0, p1, p2

    const-string p2, "zzd"

    aput-object p2, p1, p3

    const/4 p2, 0x2

    sget-object p3, Lc/d/b/a/e/d/m1;->a:Lc/d/b/a/e/d/a5;

    aput-object p3, p1, p2

    const/4 p2, 0x3

    const-string p3, "zze"

    aput-object p3, p1, p2

    const/4 p2, 0x4

    const-class p3, Lc/d/b/a/e/d/b1;

    aput-object p3, p1, p2

    const-string p2, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u100c\u0000\u0002\u001b"

    sget-object p3, Lc/d/b/a/e/d/f1;->zzf:Lc/d/b/a/e/d/f1;

    .line 1
    new-instance v0, Lc/d/b/a/e/d/q6;

    invoke-direct {v0, p3, p2, p1}, Lc/d/b/a/e/d/q6;-><init>(Lc/d/b/a/e/d/e6;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v0

    .line 2
    :pswitch_5
    new-instance p1, Lc/d/b/a/e/d/f1$a;

    invoke-direct {p1, p2}, Lc/d/b/a/e/d/f1$a;-><init>(Lc/d/b/a/e/d/k1;)V

    return-object p1

    :pswitch_6
    new-instance p1, Lc/d/b/a/e/d/f1;

    invoke-direct {p1}, Lc/d/b/a/e/d/f1;-><init>()V

    return-object p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
