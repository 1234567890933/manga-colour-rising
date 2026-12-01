.class public final synthetic Lc/d/b/a/e/a/db0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/p80;


# static fields
.field public static final a:Lc/d/b/a/e/a/p80;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/db0;

    invoke-direct {v0}, Lc/d/b/a/e/a/db0;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/db0;->a:Lc/d/b/a/e/a/p80;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lc/d/b/a/a/q$a;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
