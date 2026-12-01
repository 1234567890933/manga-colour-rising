.class public Ltech/maryandrew/mangacolorizer/BookActivity$j;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/BookActivity;->y(Le/a/a/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Le/a/a/c;

.field public final synthetic c:Ltech/maryandrew/mangacolorizer/BookActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/BookActivity;Le/a/a/c;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$j;->c:Ltech/maryandrew/mangacolorizer/BookActivity;

    iput-object p2, p0, Ltech/maryandrew/mangacolorizer/BookActivity$j;->b:Le/a/a/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$j;->c:Ltech/maryandrew/mangacolorizer/BookActivity;

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p1, Ltech/maryandrew/mangacolorizer/BookActivity;->D:Z

    .line 2
    sput-boolean v0, Le/a/a/f;->g:Z

    .line 3
    invoke-static {}, Ltech/maryandrew/mangacolorizer/Utils;->f()Ltech/maryandrew/mangacolorizer/Utils;

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$j;->b:Le/a/a/c;

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity$j;->c:Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-static {p1, v0}, Ltech/maryandrew/mangacolorizer/Utils;->p(Le/a/a/c;Landroid/content/Context;)Z

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$j;->c:Ltech/maryandrew/mangacolorizer/BookActivity;

    const v0, 0x7f1200bd

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$j;->c:Ltech/maryandrew/mangacolorizer/BookActivity;

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity$j;->b:Le/a/a/c;

    .line 4
    invoke-virtual {p1, v0}, Ltech/maryandrew/mangacolorizer/BookActivity;->y(Le/a/a/c;)V

    return-void
.end method
