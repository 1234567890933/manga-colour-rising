.class public final Lb/i/h/d;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/i/h/d$a;,
        Lb/i/h/d$b;,
        Lb/i/h/d$d;,
        Lb/i/h/d$c;
    }
.end annotation


# static fields
.field public static final a:Lb/i/h/c;

.field public static final b:Lb/i/h/c;

.field public static final c:Lb/i/h/c;

.field public static final d:Lb/i/h/c;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lb/i/h/d$d;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lb/i/h/d$d;-><init>(Lb/i/h/d$b;Z)V

    sput-object v0, Lb/i/h/d;->a:Lb/i/h/c;

    new-instance v0, Lb/i/h/d$d;

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, Lb/i/h/d$d;-><init>(Lb/i/h/d$b;Z)V

    sput-object v0, Lb/i/h/d;->b:Lb/i/h/c;

    new-instance v0, Lb/i/h/d$d;

    sget-object v1, Lb/i/h/d$a;->a:Lb/i/h/d$a;

    invoke-direct {v0, v1, v2}, Lb/i/h/d$d;-><init>(Lb/i/h/d$b;Z)V

    sput-object v0, Lb/i/h/d;->c:Lb/i/h/c;

    new-instance v0, Lb/i/h/d$d;

    invoke-direct {v0, v1, v3}, Lb/i/h/d$d;-><init>(Lb/i/h/d$b;Z)V

    sput-object v0, Lb/i/h/d;->d:Lb/i/h/c;

    return-void
.end method
