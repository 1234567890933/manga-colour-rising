.class public final synthetic Lc/d/b/a/e/a/ik;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/wk;


# static fields
.field public static final a:Lc/d/b/a/e/a/wk;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/ik;

    invoke-direct {v0}, Lc/d/b/a/e/a/ik;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/ik;->a:Lc/d/b/a/e/a/wk;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/ys;)Ljava/lang/Object;
    .locals 2

    invoke-interface {p1}, Lc/d/b/a/e/a/ys;->m()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1
.end method
